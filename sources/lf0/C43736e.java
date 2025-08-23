package lf0;

import af0.EnumC0756c;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import bf0.InterfaceC6448a;
import bg0.C6505b;
import bg0.C6506c;
import bg0.InterfaceC6504a;
import cg0.C8155d;
import cg0.C8157f;
import cg0.C8158g;
import cg0.C8159h;
import cg0.InterfaceC8152a;
import cg0.InterfaceC8153b;
import cg0.InterfaceC8160i;
import com.datadog.android.core.internal.system.BroadcastReceiverSystemInfoProvider;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.C19435m;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import dg0.C21738a;
import dg0.C21742e;
import dg0.InterfaceC21743f;
import eg0.C24716d;
import eg0.C24717e;
import eg0.C24718f;
import eg0.EnumC24714b;
import eg0.InterfaceC24713a;
import eg0.InterfaceC24719g;
import ff0.RawBatchEvent;
import fg0.C27221a;
import fg0.C27223c;
import fg0.C27224d;
import fg0.InterfaceC27222b;
import gg0.C29924b;
import gg0.C29930h;
import hf0.C32017c;
import if0.BackPressureStrategy;
import if0.Configuration;
import if0.EnumC34188c;
import if0.EnumC34189d;
import if0.EnumC34192g;
import if0.InterfaceC34193h;
import ig0.InterfaceC34214b;
import io.ably.lib.transport.Defaults;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import kotlin.p385io.TextStreamsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import lg0.InterfaceExecutorServiceC43844a;
import of0.C57456f;
import of0.C57459i;
import okhttp3.CipherSuite;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.TlsVersion;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import rg0.C65400c;
import rg0.C65403f;
import rg0.C65404g;
import rg0.C65405h;
import rg0.C65406i;
import rg0.InterfaceC65401d;
import sf0.C68648a;
import tf0.C72508a;
import tf0.C72509b;
import tf0.C72512e;
import tf0.InterfaceC72510c;
import uf0.C75587l;
import vq3.C78251a;
import vq3.InterfaceC78255e;
import wf0.C79365b;
import wf0.C79366c;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79370g;
import wf0.InterfaceC79371h;
import xf0.C82667j;
import yf0.InterfaceC85329c;
import yg0.EnumC85379a;
import yh0.InterfaceC85432a;

/* compiled from: CoreFeature.kt */
@Metadata(m122959d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 ³\u00022\u00020\u0001:\u0001KB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010&J\u000f\u0010/\u001a\u00020\u0011H\u0002¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b0\u0010\u0017J\u000f\u00101\u001a\u00020\u0011H\u0002¢\u0006\u0004\b1\u0010,J\u000f\u00102\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u0010,J\u000f\u00103\u001a\u00020\u0011H\u0002¢\u0006\u0004\b3\u0010,J-\u00105\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u00104\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0011¢\u0006\u0004\b7\u0010,J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020\u000f¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020?2\u0006\u0010;\u001a\u00020\u000f¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020BH\u0001¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0011H\u0001¢\u0006\u0004\bF\u0010,J\u0017\u0010I\u001a\u00020\u00112\u0006\u0010H\u001a\u00020GH\u0001¢\u0006\u0004\bI\u0010JR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010X\u001a\u00020S8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR*\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010\u007f\u001a\u00020y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0086\u0001\u001a\u00030\u0080\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b2\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R)\u0010\u008d\u0001\u001a\u00030\u0087\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b3\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R)\u0010\u0094\u0001\u001a\u00030\u008e\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b=\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R)\u0010\u009b\u0001\u001a\u00030\u0095\u00018\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0005\b@\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R+\u0010¢\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bF\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R(\u0010¨\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0005\b§\u0001\u0010\u0013R(\u0010¬\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b©\u0001\u0010¤\u0001\u001a\u0006\bª\u0001\u0010¦\u0001\"\u0005\b«\u0001\u0010\u0013R*\u0010´\u0001\u001a\u00030\u00ad\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R(\u0010¸\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010¤\u0001\u001a\u0006\b¶\u0001\u0010¦\u0001\"\u0005\b·\u0001\u0010\u0013R(\u0010¼\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b¹\u0001\u0010¤\u0001\u001a\u0006\bº\u0001\u0010¦\u0001\"\u0005\b»\u0001\u0010\u0013R(\u0010À\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b½\u0001\u0010¤\u0001\u001a\u0006\b¾\u0001\u0010¦\u0001\"\u0005\b¿\u0001\u0010\u0013R*\u0010Ç\u0001\u001a\u00030Á\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¥\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R(\u0010Ê\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010¤\u0001\u001a\u0006\bÈ\u0001\u0010¦\u0001\"\u0005\bÉ\u0001\u0010\u0013R'\u0010Í\u0001\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b\\\u0010¤\u0001\u001a\u0006\bË\u0001\u0010¦\u0001\"\u0005\bÌ\u0001\u0010\u0013R*\u0010Ô\u0001\u001a\u00030Î\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\b½\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R*\u0010Ú\u0001\u001a\u00030Õ\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÈ\u0001\u0010Ö\u0001\u001a\u0006\bÂ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010á\u0001\u001a\u00030Û\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÜ\u0001\u0010Ý\u0001\u001a\u0006\b¹\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R)\u0010è\u0001\u001a\u00030â\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bd\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R)\u0010ï\u0001\u001a\u00030é\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bV\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R*\u0010ò\u0001\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010¤\u0001\u001a\u0006\b©\u0001\u0010¦\u0001\"\u0005\bñ\u0001\u0010\u0013R,\u0010ù\u0001\u001a\u0005\u0018\u00010ó\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bô\u0001\u0010õ\u0001\u001a\u0006\bÏ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R*\u0010\u0081\u0002\u001a\u00030ú\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R*\u0010\u0089\u0002\u001a\u00030\u0082\u00028\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\b\u0083\u0002\u0010\u0084\u0002\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002\"\u0006\b\u0087\u0002\u0010\u0088\u0002R*\u0010\u0090\u0002\u001a\u00030\u008a\u00028\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\b\u008b\u0002\u0010\u008c\u0002\u001a\u0006\bµ\u0001\u0010\u008d\u0002\"\u0006\b\u008e\u0002\u0010\u008f\u0002R*\u0010\u0097\u0002\u001a\u00030\u0091\u00028\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\bä\u0001\u0010\u0092\u0002\u001a\u0006\b\u0093\u0002\u0010\u0094\u0002\"\u0006\b\u0095\u0002\u0010\u0096\u0002R)\u0010\u009d\u0002\u001a\u00030\u0098\u00028\u0000@\u0000X\u0080.¢\u0006\u0017\n\u0005\bl\u0010\u0099\u0002\u001a\u0006\b£\u0001\u0010\u009a\u0002\"\u0006\b\u009b\u0002\u0010\u009c\u0002R;\u0010¢\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0013\u0012\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u009f\u00020\u009e\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010 \u0002\u001a\u0006\bÜ\u0001\u0010¡\u0002R \u0010¤\u0002\u001a\u0004\u0018\u00010\f8AX\u0080\u0084\u0002¢\u0006\u000e\n\u0005\b\u001f\u0010£\u0002\u001a\u0005\bô\u0001\u0010\u000eR!\u0010¥\u0002\u001a\u00030\u0091\u00028CX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b°\u0001\u0010£\u0002\u001a\u0006\bû\u0001\u0010\u0094\u0002R(\u0010©\u0002\u001a\n\u0012\u0005\u0012\u00030§\u00020¦\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0002\u0010£\u0002\u001a\u0006\b\u0083\u0002\u0010¨\u0002R,\u0010«\u0002\u001a\u0005\u0018\u00010ª\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b«\u0002\u0010¬\u0002\u001a\u0006\b\u008b\u0002\u0010\u00ad\u0002\"\u0006\b®\u0002\u0010¯\u0002R,\u0010±\u0002\u001a\u0005\u0018\u00010°\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b±\u0002\u0010²\u0002\u001a\u0006\b³\u0002\u0010´\u0002\"\u0006\bµ\u0002\u0010¶\u0002R\u0017\u0010¸\u0002\u001a\u00020G8@X\u0080\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010·\u0002R\u0019\u0010º\u0002\u001a\u0004\u0018\u00010G8@X\u0080\u0004¢\u0006\b\u001a\u0006\bð\u0001\u0010¹\u0002¨\u0006»\u0002"}, m122960d2 = {"Llf0/e;", "", "Lbf0/a;", "internalLogger", "Leg0/a;", "appStartTimeProvider", "Llg0/a$a;", "executorServiceFactory", "Ldg0/f;", "scheduledExecutorServiceFactory", "<init>", "(Lbf0/a;Leg0/a;Llg0/a$a;Ldg0/f;)V", "Lcom/google/gson/m;", "k0", "()Lcom/google/gson/m;", "", "nativeSourceType", "", "g0", "(Ljava/lang/String;)V", "Landroid/content/Context;", "appContext", "e0", "(Landroid/content/Context;)V", "P", "(Landroid/content/Context;)Landroid/content/Context;", "Lif0/e;", "configuration", "h0", "(Landroid/content/Context;Lif0/e;)V", "Landroid/content/pm/PackageInfo;", "L", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "context", "i0", "(Landroid/content/Context;)Ljava/lang/String;", "Lif0/e$e;", "j0", "(Lif0/e$e;)V", "Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "v0", "(Landroid/content/Context;Lyg0/a;)V", "y0", "()V", "w0", "x0", "u0", "l0", "z0", "k", "l", "sdkInstanceId", "c0", "(Landroid/content/Context;Ljava/lang/String;Lif0/e;Lyg0/a;)V", "A0", "Lwf0/e;", "j", "()Lwf0/e;", "executorContext", "Ljava/util/concurrent/ExecutorService;", "m", "(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "n", "(Ljava/lang/String;)Ljava/util/concurrent/ScheduledExecutorService;", "", "data", "C0", "([B)V", "o", "", "anrTimestamp", "B0", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbf0/a;", "b", "Leg0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Llg0/a$a;", "d", "Ldg0/f;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "C", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/lang/ref/WeakReference;", PhoneLaunchActivity.TAG, "Ljava/lang/ref/WeakReference;", "x", "()Ljava/lang/ref/WeakReference;", "setContextRef$dd_sdk_android_core_release", "(Ljava/lang/ref/WeakReference;)V", "contextRef", "Lsf0/a;", "g", "Lsf0/a;", "B", "()Lsf0/a;", "setFirstPartyHostHeaderTypeResolver$dd_sdk_android_core_release", "(Lsf0/a;)V", "firstPartyHostHeaderTypeResolver", "Ltf0/c;", "h", "Ltf0/c;", "J", "()Ltf0/c;", "setNetworkInfoProvider$dd_sdk_android_core_release", "(Ltf0/c;)V", "networkInfoProvider", "Lcg0/i;", "i", "Lcg0/i;", "V", "()Lcg0/i;", "setSystemInfoProvider$dd_sdk_android_core_release", "(Lcg0/i;)V", "systemInfoProvider", "Leg0/g;", "Leg0/g;", "W", "()Leg0/g;", "setTimeProvider$dd_sdk_android_core_release", "(Leg0/g;)V", "timeProvider", "Lbg0/a;", "Lbg0/a;", "X", "()Lbg0/a;", "setTrackingConsentProvider$dd_sdk_android_core_release", "(Lbg0/a;)V", "trackingConsentProvider", "Lfg0/b;", "Lfg0/b;", "a0", "()Lfg0/b;", "setUserInfoProvider$dd_sdk_android_core_release", "(Lfg0/b;)V", "userInfoProvider", "Llf0/a;", "Llf0/a;", "w", "()Llf0/a;", "setContextProvider$dd_sdk_android_core_release", "(Llf0/a;)V", "contextProvider", "Lokhttp3/OkHttpClient;", "Lokhttp3/OkHttpClient;", "K", "()Lokhttp3/OkHttpClient;", "o0", "(Lokhttp3/OkHttpClient;)V", "okHttpClient", "Lvq3/e;", "Lvq3/e;", "getKronosClock$dd_sdk_android_core_release", "()Lvq3/e;", "setKronosClock$dd_sdk_android_core_release", "(Lvq3/e;)V", "kronosClock", "p", "Ljava/lang/String;", Defaults.ABLY_VERSION_PARAM, "()Ljava/lang/String;", "setClientToken$dd_sdk_android_core_release", "clientToken", "q", "getPackageName$dd_sdk_android_core_release", "setPackageName$dd_sdk_android_core_release", "packageName", "Lcg0/b;", "r", "Lcg0/b;", "M", "()Lcg0/b;", "setPackageVersionProvider$dd_sdk_android_core_release", "(Lcg0/b;)V", "packageVersionProvider", "s", "R", "setServiceName$dd_sdk_android_core_release", "serviceName", "t", "T", "r0", "sourceName", "u", "Q", "q0", "sdkVersion", "", "Z", "f0", "()Z", "setMainProcess$dd_sdk_android_core_release", "(Z)V", "isMainProcess", "z", "setEnvName$dd_sdk_android_core_release", "envName", "b0", "setVariant$dd_sdk_android_core_release", "variant", "Lif0/d;", "y", "Lif0/d;", "()Lif0/d;", "setBatchSize$dd_sdk_android_core_release", "(Lif0/d;)V", "batchSize", "Lif0/g;", "Lif0/g;", "()Lif0/g;", "setUploadFrequency$dd_sdk_android_core_release", "(Lif0/g;)V", "uploadFrequency", "Lif0/c;", "A", "Lif0/c;", "()Lif0/c;", "setBatchProcessingLevel$dd_sdk_android_core_release", "(Lif0/c;)V", "batchProcessingLevel", "Lrg0/d;", "Lrg0/d;", "I", "()Lrg0/d;", "setNdkCrashHandler$dd_sdk_android_core_release", "(Lrg0/d;)V", "ndkCrashHandler", "Laf0/c;", "Laf0/c;", "S", "()Laf0/c;", "setSite$dd_sdk_android_core_release", "(Laf0/c;)V", "site", "D", "setAppBuildId$dd_sdk_android_core_release", "appBuildId", "Lif0/h;", "E", "Lif0/h;", "()Lif0/h;", "setCustomUploadSchedulerStrategy$dd_sdk_android_core_release", "(Lif0/h;)V", "customUploadSchedulerStrategy", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "F", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "Y", "()Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "t0", "(Ljava/util/concurrent/ScheduledThreadPoolExecutor;)V", "uploadExecutorService", "Llg0/a;", "G", "Llg0/a;", "N", "()Llg0/a;", "p0", "(Llg0/a;)V", "persistenceExecutorService", "Lif0/b;", "H", "Lif0/b;", "()Lif0/b;", "n0", "(Lif0/b;)V", "backpressureStrategy", "Ljava/io/File;", "Ljava/io/File;", "U", "()Ljava/io/File;", "s0", "(Ljava/io/File;)V", "storageDir", "Lcg0/a;", "Lcg0/a;", "()Lcg0/a;", "m0", "(Lcg0/a;)V", "androidInfoProvider", "", "", "Ljava/util/Map;", "()Ljava/util/Map;", "featuresContext", "Lkotlin/Lazy;", "lastViewEvent", "lastViewEventFile", "Lwf0/h;", "Lff0/f;", "()Lwf0/h;", "lastViewEventFileWriter", "Lyh0/a;", "localDataEncryption", "Lyh0/a;", "()Lyh0/a;", "setLocalDataEncryption$dd_sdk_android_core_release", "(Lyh0/a;)V", "Lig0/b$b;", "persistenceStrategyFactory", "Lig0/b$b;", "O", "()Lig0/b$b;", "setPersistenceStrategyFactory$dd_sdk_android_core_release", "(Lig0/b$b;)V", "()J", "appStartTimeNs", "()Ljava/lang/Long;", "lastFatalAnrSent", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf0.e */
/* loaded from: classes17.dex */
public final class C43736e {

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: P */
    @NotNull
    public static final InterfaceExecutorServiceC43844a.a f175137P = new InterfaceExecutorServiceC43844a.a() { // from class: lf0.c
        @Override // lg0.InterfaceExecutorServiceC43844a.a
        /* renamed from: a */
        public final InterfaceExecutorServiceC43844a mo137316a(InterfaceC6448a interfaceC6448a, String str, BackPressureStrategy backPressureStrategy) {
            return C43736e.m137320d(interfaceC6448a, str, backPressureStrategy);
        }
    };

    /* renamed from: Q */
    @NotNull
    public static final InterfaceC21743f f175138Q = new InterfaceC21743f() { // from class: lf0.d
        @Override // dg0.InterfaceC21743f
        /* renamed from: a */
        public final ScheduledExecutorService mo63848a(InterfaceC6448a interfaceC6448a, String str, BackPressureStrategy backPressureStrategy) {
            return C43736e.m137322e(interfaceC6448a, str, backPressureStrategy);
        }
    };

    /* renamed from: R */
    public static final long f175139R = TimeUnit.SECONDS.toMillis(45);

    /* renamed from: S */
    @NotNull
    public static final CipherSuite[] f175140S = {CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384};

    /* renamed from: T */
    public static boolean f175141T;

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public EnumC34188c batchProcessingLevel;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public InterfaceC65401d ndkCrashHandler;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public EnumC0756c site;

    /* renamed from: D, reason: from kotlin metadata */
    public String appBuildId;

    /* renamed from: E, reason: from kotlin metadata */
    public InterfaceC34193h customUploadSchedulerStrategy;

    /* renamed from: F, reason: from kotlin metadata */
    public ScheduledThreadPoolExecutor uploadExecutorService;

    /* renamed from: G, reason: from kotlin metadata */
    public InterfaceExecutorServiceC43844a persistenceExecutorService;

    /* renamed from: H, reason: from kotlin metadata */
    public BackPressureStrategy backpressureStrategy;

    /* renamed from: I, reason: from kotlin metadata */
    public File storageDir;

    /* renamed from: J, reason: from kotlin metadata */
    public InterfaceC8152a androidInfoProvider;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Map<String, Object>> featuresContext;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final Lazy lastViewEvent;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final Lazy lastViewEventFile;

    /* renamed from: N, reason: from kotlin metadata */
    @NotNull
    public final Lazy lastViewEventFileWriter;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24713a appStartTimeProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceExecutorServiceC43844a.a executorServiceFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21743f scheduledExecutorServiceFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public WeakReference<Context> contextRef;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public C68648a firstPartyHostHeaderTypeResolver;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC72510c networkInfoProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC8160i systemInfoProvider;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC24719g timeProvider;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC6504a trackingConsentProvider;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC27222b userInfoProvider;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC43732a contextProvider;

    /* renamed from: n, reason: from kotlin metadata */
    public OkHttpClient okHttpClient;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC78255e kronosClock;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public String clientToken;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String packageName;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public InterfaceC8153b packageVersionProvider;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String serviceName;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String sourceName;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public String sdkVersion;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean isMainProcess;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public String envName;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public String variant;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public EnumC34189d batchSize;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public EnumC34192g uploadFrequency;

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010R\u0014\u0010\u001f\u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0014\u0010 \u001a\u00020\u001a8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0014\u0010!\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\u0006\n\u0004\b!\u0010\u0010¨\u0006\""}, m122960d2 = {"Llf0/e$a;", "", "<init>", "()V", "Llg0/a$a;", "DEFAULT_FLUSHABLE_EXECUTOR_SERVICE_FACTORY", "Llg0/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llg0/a$a;", "Ldg0/f;", "DEFAULT_SCHEDULED_EXECUTOR_SERVICE_FACTORY", "Ldg0/f;", "b", "()Ldg0/f;", "", "BUILD_ID_FILE_NAME", "Ljava/lang/String;", "BUILD_ID_IS_MISSING_INFO_MESSAGE", "BUILD_ID_READ_ERROR", "", "CORE_DEFAULT_POOL_SIZE", "I", "DATADOG_STORAGE_DIR_NAME", "DEFAULT_APP_VERSION", "DEFAULT_SDK_VERSION", "DEFAULT_SOURCE_NAME", "", "DRAIN_WAIT_SECONDS", "J", "LAST_FATAL_ANR_SENT_FILE_NAME", "LAST_RUM_VIEW_EVENT_FILE_NAME", "NTP_CACHE_EXPIRATION_MINUTES", "NTP_DELAY_BETWEEN_SYNCS_MINUTES", "SDK_INITIALIZED_IN_SECONDARY_PROCESS_WARNING_MESSAGE", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceExecutorServiceC43844a.a m137398a() {
            return C43736e.f175137P;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC21743f m137399b() {
            return C43736e.f175138Q;
        }

        public Companion() {
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f175182d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to read your application's version name";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$c */
    public static final class c extends Lambda implements Function0<File> {

        /* renamed from: d */
        public final /* synthetic */ Context f175183d;

        /* renamed from: e */
        public final /* synthetic */ String f175184e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str) {
            super(0);
            this.f175183d = context;
            this.f175184e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final File invoke() {
            File cacheDir = this.f175183d.getCacheDir();
            String str = String.format(Locale.US, "datadog-%s", Arrays.copyOf(new Object[]{this.f175184e}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return new File(cacheDir, str);
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f175185d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to launch a synchronize local time with an NTP server.";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcom/google/gson/m;", "g", "()Lcom/google/gson/m;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.e$e */
    public static final class e extends Lambda implements Function0<C19435m> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C19435m invoke() {
            C19435m c19435mM137367k0 = C43736e.this.m137367k0();
            if (c19435mM137367k0 != null) {
                C43736e.this.m137374o();
            }
            return c19435mM137367k0;
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "Ljava/io/File;", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$f */
    public static final class f extends Lambda implements Function0<File> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final File invoke() {
            return new File(C43736e.this.m137350U(), "last_view_event");
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lyf0/c;", "g", "()Lyf0/c;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.e$g */
    public static final class g extends Lambda implements Function0<InterfaceC85329c> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC85329c invoke() {
            InterfaceC85329c.Companion companion = InterfaceC85329c.INSTANCE;
            InterfaceC6448a interfaceC6448a = C43736e.this.internalLogger;
            C43736e.this.m137337H();
            return companion.m268143a(interfaceC6448a, null);
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcom/google/gson/m;", "g", "()Lcom/google/gson/m;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.e$h */
    public static final class h extends Lambda implements Function0<C19435m> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C19435m invoke() {
            return C43736e.this.m137334E();
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f175190d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Build ID is not found in the application assets. If you are using obfuscation, please use Datadog Gradle Plugin 1.13.0 or above to be able to de-obfuscate stacktraces.";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final j f175191d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Failed to read Build ID information, de-obfuscation may not work properly.";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final k f175192d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Datadog SDK was initialized in a secondary process: although data will still be captured, nothing will be uploaded from this process. Make sure to also initialize the SDK from the main process of your application.";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$l */
    public static final class l extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final l f175193d = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Thread was unable to set its own interrupted state";
        }
    }

    /* compiled from: CoreFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.e$m */
    public static final class m extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final m f175194d = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Trying to shut down Kronos when it is already not running";
        }
    }

    public C43736e(@NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC24713a appStartTimeProvider, @NotNull InterfaceExecutorServiceC43844a.a executorServiceFactory, @NotNull InterfaceC21743f scheduledExecutorServiceFactory) {
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(appStartTimeProvider, "appStartTimeProvider");
        Intrinsics.checkNotNullParameter(executorServiceFactory, "executorServiceFactory");
        Intrinsics.checkNotNullParameter(scheduledExecutorServiceFactory, "scheduledExecutorServiceFactory");
        this.internalLogger = internalLogger;
        this.appStartTimeProvider = appStartTimeProvider;
        this.executorServiceFactory = executorServiceFactory;
        this.scheduledExecutorServiceFactory = scheduledExecutorServiceFactory;
        this.initialized = new AtomicBoolean(false);
        this.contextRef = new WeakReference<>(null);
        this.firstPartyHostHeaderTypeResolver = new C68648a(C41077t.m123590j());
        this.networkInfoProvider = new C72512e();
        this.systemInfoProvider = new C8159h();
        this.timeProvider = new C24718f();
        this.trackingConsentProvider = new C6505b();
        this.userInfoProvider = new C27223c();
        this.contextProvider = new C43742k();
        this.clientToken = "";
        this.packageName = "";
        this.packageVersionProvider = new C8158g();
        this.serviceName = "";
        this.sourceName = "android";
        this.sdkVersion = "2.22.0";
        this.isMainProcess = true;
        this.envName = "";
        this.variant = "";
        this.batchSize = EnumC34189d.MEDIUM;
        this.uploadFrequency = EnumC34192g.AVERAGE;
        this.batchProcessingLevel = EnumC34188c.MEDIUM;
        this.ndkCrashHandler = new C65406i();
        this.site = EnumC0756c.US1;
        this.featuresContext = new ConcurrentHashMap();
        this.lastViewEvent = LazyKt__LazyJVMKt.m122956b(new e());
        this.lastViewEventFile = LazyKt__LazyJVMKt.m122956b(new f());
        this.lastViewEventFileWriter = LazyKt__LazyJVMKt.m122956b(new g());
    }

    /* renamed from: d */
    public static final InterfaceExecutorServiceC43844a m137320d(InterfaceC6448a logger, String executorContext, BackPressureStrategy backPressureStrategy) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        Intrinsics.checkNotNullParameter(backPressureStrategy, "backPressureStrategy");
        return new C21738a(logger, executorContext, backPressureStrategy);
    }

    /* renamed from: d0 */
    public static final void m137321d0(C43736e this$0, Context appContext) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(appContext, "$appContext");
        this$0.m137359e0(appContext);
    }

    /* renamed from: e */
    public static final ScheduledExecutorService m137322e(InterfaceC6448a logger, String executorContext, BackPressureStrategy backPressureStrategy) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        Intrinsics.checkNotNullParameter(backPressureStrategy, "backPressureStrategy");
        return new C21742e(1, executorContext, logger, backPressureStrategy);
    }

    @NotNull
    /* renamed from: A */
    public final Map<String, Map<String, Object>> m137327A() {
        return this.featuresContext;
    }

    /* renamed from: A0 */
    public final void m137328A0() {
        if (this.initialized.get()) {
            Context context = this.contextRef.get();
            if (context != null) {
                this.networkInfoProvider.unregister(context);
                this.systemInfoProvider.unregister(context);
            }
            this.contextRef.clear();
            this.trackingConsentProvider.mo28322d();
            m137366k();
            m137368l();
            m137397z0();
            try {
                InterfaceC78255e interfaceC78255e = this.kronosClock;
                if (interfaceC78255e != null) {
                    interfaceC78255e.shutdown();
                }
            } catch (IllegalStateException e14) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, m.f175194d, e14, false, null, 48, null);
            }
            this.featuresContext.clear();
            this.initialized.set(false);
            this.ndkCrashHandler = new C65406i();
            this.trackingConsentProvider = new C6505b();
            this.contextProvider = new C43742k();
        }
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final C68648a getFirstPartyHostHeaderTypeResolver() {
        return this.firstPartyHostHeaderTypeResolver;
    }

    /* renamed from: B0 */
    public final void m137330B0(long anrTimestamp) {
        C79365b.m250189p(new File(m137350U(), "last_fatal_anr_sent"), String.valueOf(anrTimestamp), Charsets.UTF_8, this.internalLogger);
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final AtomicBoolean getInitialized() {
        return this.initialized;
    }

    /* renamed from: C0 */
    public final void m137332C0(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        m137336G().mo250171b(m137335F(), new RawBatchEvent(data, null, 2, null), false);
    }

    /* renamed from: D */
    public final Long m137333D() {
        String strM250185l;
        File file = new File(m137350U(), "last_fatal_anr_sent");
        if (!C79365b.m250177d(file, this.internalLogger) || (strM250185l = C79365b.m250185l(file, Charsets.UTF_8, this.internalLogger)) == null) {
            return null;
        }
        return StringsKt.m130275q(strM250185l);
    }

    /* renamed from: E */
    public final C19435m m137334E() {
        return (C19435m) this.lastViewEvent.getValue();
    }

    /* renamed from: F */
    public final File m137335F() {
        return (File) this.lastViewEventFile.getValue();
    }

    /* renamed from: G */
    public final InterfaceC79371h<RawBatchEvent> m137336G() {
        return (InterfaceC79371h) this.lastViewEventFileWriter.getValue();
    }

    /* renamed from: H */
    public final InterfaceC85432a m137337H() {
        return null;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final InterfaceC65401d getNdkCrashHandler() {
        return this.ndkCrashHandler;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final InterfaceC72510c getNetworkInfoProvider() {
        return this.networkInfoProvider;
    }

    @NotNull
    /* renamed from: K */
    public final OkHttpClient m137340K() {
        OkHttpClient okHttpClient = this.okHttpClient;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        Intrinsics.m123828w("okHttpClient");
        return null;
    }

    /* renamed from: L */
    public final PackageInfo m137341L(Context appContext) {
        try {
            PackageManager packageManager = appContext.getPackageManager();
            return Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(this.packageName, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(this.packageName, 0);
        } catch (PackageManager.NameNotFoundException e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.USER, b.f175182d, e14, false, null, 48, null);
            return null;
        }
    }

    @NotNull
    /* renamed from: M, reason: from getter */
    public final InterfaceC8153b getPackageVersionProvider() {
        return this.packageVersionProvider;
    }

    @NotNull
    /* renamed from: N */
    public final InterfaceExecutorServiceC43844a m137343N() {
        InterfaceExecutorServiceC43844a interfaceExecutorServiceC43844a = this.persistenceExecutorService;
        if (interfaceExecutorServiceC43844a != null) {
            return interfaceExecutorServiceC43844a;
        }
        Intrinsics.m123828w("persistenceExecutorService");
        return null;
    }

    /* renamed from: O */
    public final InterfaceC34214b.b m137344O() {
        return null;
    }

    /* renamed from: P */
    public final Context m137345P(Context appContext) {
        Context contextCreateDeviceProtectedStorageContext = appContext.createDeviceProtectedStorageContext();
        return contextCreateDeviceProtectedStorageContext == null ? appContext : contextCreateDeviceProtectedStorageContext;
    }

    @NotNull
    /* renamed from: Q, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    @NotNull
    /* renamed from: R, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    @NotNull
    /* renamed from: S, reason: from getter */
    public final EnumC0756c getSite() {
        return this.site;
    }

    @NotNull
    /* renamed from: T, reason: from getter */
    public final String getSourceName() {
        return this.sourceName;
    }

    @NotNull
    /* renamed from: U */
    public final File m137350U() {
        File file = this.storageDir;
        if (file != null) {
            return file;
        }
        Intrinsics.m123828w("storageDir");
        return null;
    }

    @NotNull
    /* renamed from: V, reason: from getter */
    public final InterfaceC8160i getSystemInfoProvider() {
        return this.systemInfoProvider;
    }

    @NotNull
    /* renamed from: W, reason: from getter */
    public final InterfaceC24719g getTimeProvider() {
        return this.timeProvider;
    }

    @NotNull
    /* renamed from: X, reason: from getter */
    public final InterfaceC6504a getTrackingConsentProvider() {
        return this.trackingConsentProvider;
    }

    @NotNull
    /* renamed from: Y */
    public final ScheduledThreadPoolExecutor m137354Y() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.uploadExecutorService;
        if (scheduledThreadPoolExecutor != null) {
            return scheduledThreadPoolExecutor;
        }
        Intrinsics.m123828w("uploadExecutorService");
        return null;
    }

    @NotNull
    /* renamed from: Z, reason: from getter */
    public final EnumC34192g getUploadFrequency() {
        return this.uploadFrequency;
    }

    @NotNull
    /* renamed from: a0, reason: from getter */
    public final InterfaceC27222b getUserInfoProvider() {
        return this.userInfoProvider;
    }

    @NotNull
    /* renamed from: b0, reason: from getter */
    public final String getVariant() {
        return this.variant;
    }

    /* renamed from: c0 */
    public final void m137358c0(@NotNull final Context appContext, @NotNull String sdkInstanceId, @NotNull Configuration configuration, @NotNull EnumC85379a consent) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(sdkInstanceId, "sdkInstanceId");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(consent, "consent");
        if (this.initialized.get()) {
            return;
        }
        m137365j0(configuration.getCoreConfig());
        m137362h0(appContext, configuration);
        m137369l0(appContext);
        m137387u0();
        C29924b.m89288a(m137343N(), "NTP Sync initialization", C29930h.m89303a(), new Runnable() { // from class: lf0.b
            @Override // java.lang.Runnable
            public final void run() {
                C43736e.m137321d0(this.f175134d, appContext);
            }
        });
        m137393x0(configuration.getCoreConfig());
        this.firstPartyHostHeaderTypeResolver.m214617e(configuration.getCoreConfig().m101887h());
        m137371m0(new C8155d(appContext));
        m137383s0((File) C32017c.m94804a(new c(appContext, sdkInstanceId)));
        Object obj = configuration.m101867d().get("_dd.native_source_type");
        m137361g0(obj instanceof String ? (String) obj : null);
        m137389v0(appContext, consent);
        this.initialized.set(true);
        this.contextProvider = new C43737f(this);
    }

    /* renamed from: e0 */
    public final void m137359e0(Context appContext) {
        Context contextM137345P = m137345P(appContext);
        C78251a c78251a = C78251a.f320553a;
        List listM123530q = C41063f.m123530q(EnumC24714b.NTP_0, EnumC24714b.NTP_1, EnumC24714b.NTP_2, EnumC24714b.NTP_3);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123530q, 10));
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC24714b) it.next()).getHost());
        }
        TimeUnit timeUnit = TimeUnit.MINUTES;
        long millis = timeUnit.toMillis(30L);
        InterfaceC78255e interfaceC78255eM245801c = C78251a.m245801c(contextM137345P, new C24717e(this.internalLogger), arrayList, 0L, timeUnit.toMillis(5L), millis, 0L, 72, null);
        if (!f175141T) {
            try {
                interfaceC78255eM245801c.mo245811b();
            } catch (IllegalStateException e14) {
                InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, d.f175185d, e14, false, null, 48, null);
            }
        }
        this.timeProvider = new C24716d(interfaceC78255eM245801c);
        this.kronosClock = interfaceC78255eM245801c;
    }

    /* renamed from: f0, reason: from getter */
    public final boolean getIsMainProcess() {
        return this.isMainProcess;
    }

    /* renamed from: g0 */
    public final void m137361g0(String nativeSourceType) {
        if (this.isMainProcess) {
            File fileM137350U = m137350U();
            InterfaceExecutorServiceC43844a interfaceExecutorServiceC43844aM137343N = m137343N();
            C65403f c65403f = new C65403f(this.internalLogger);
            C72509b c72509b = new C72509b(this.internalLogger);
            C27224d c27224d = new C27224d(this.internalLogger);
            InterfaceC6448a interfaceC6448a = this.internalLogger;
            InterfaceC79370g interfaceC79370gM250222a = InterfaceC79370g.INSTANCE.m250222a(interfaceC6448a, null);
            h hVar = new h();
            if (nativeSourceType == null) {
                nativeSourceType = "ndk";
            }
            C65400c c65400c = new C65400c(fileM137350U, interfaceExecutorServiceC43844aM137343N, c65403f, c72509b, c27224d, interfaceC6448a, interfaceC79370gM250222a, hVar, nativeSourceType);
            this.ndkCrashHandler = c65400c;
            c65400c.mo204603b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* renamed from: h0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m137362h0(android.content.Context r4, if0.Configuration r5) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getPackageName()
            java.lang.String r1 = "appContext.packageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r3.packageName = r0
            android.content.pm.PackageInfo r0 = r3.m137341L(r4)
            if (r0 == 0) goto L1d
            java.lang.String r2 = r0.versionName
            if (r2 != 0) goto L1b
            int r0 = r0.versionCode
            java.lang.String r2 = java.lang.String.valueOf(r0)
        L1b:
            if (r2 != 0) goto L1f
        L1d:
            java.lang.String r2 = "?"
        L1f:
            cg0.e r0 = new cg0.e
            r0.<init>(r2)
            r3.packageVersionProvider = r0
            java.lang.String r0 = r5.getClientToken()
            r3.clientToken = r0
            java.lang.String r0 = r5.getService()
            if (r0 != 0) goto L39
            java.lang.String r0 = r4.getPackageName()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        L39:
            r3.serviceName = r0
            java.lang.String r0 = r5.getEnv()
            r3.envName = r0
            java.lang.String r5 = r5.getVariant()
            r3.variant = r5
            java.lang.String r5 = r3.m137363i0(r4)
            r3.appBuildId = r5
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference
            r5.<init>(r4)
            r3.contextRef = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: lf0.C43736e.m137362h0(android.content.Context, if0.e):void");
    }

    /* renamed from: i0 */
    public final String m137363i0(Context context) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open("datadog.buildId");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(BUILD_ID_FILE_NAME)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), Segment.SIZE);
            try {
                String string = StringsKt.m130352t1(TextStreamsKt.m123725f(bufferedReader)).toString();
                CloseableKt.m123703a(bufferedReader, null);
                return string;
            } finally {
            }
        } catch (FileNotFoundException unused) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, i.f175190d, null, false, null, 56, null);
            return null;
        } catch (Exception e14) {
            InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.ERROR, C41063f.m123530q(InterfaceC6448a.d.USER, InterfaceC6448a.d.TELEMETRY), j.f175191d, e14, false, null, 48, null);
            return null;
        }
    }

    @NotNull
    /* renamed from: j */
    public final FilePersistenceConfig m137364j() {
        return new FilePersistenceConfig(this.batchSize.getWindowDurationMs(), 0L, 0L, 0, 0L, 0L, 0L, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* renamed from: j0 */
    public final void m137365j0(Configuration.Core configuration) {
        this.batchSize = configuration.getBatchSize();
        this.uploadFrequency = configuration.getUploadFrequency();
        configuration.m101886g();
        configuration.m101889j();
        this.site = configuration.getSite();
        m137373n0(configuration.getBackpressureStrategy());
        this.customUploadSchedulerStrategy = configuration.getUploadSchedulerStrategy();
    }

    /* renamed from: k */
    public final void m137366k() {
        this.clientToken = "";
        this.packageName = "";
        this.packageVersionProvider = new C8158g();
        this.serviceName = "";
        this.sourceName = "android";
        this.sdkVersion = "2.22.0";
        this.isMainProcess = true;
        this.envName = "";
        this.variant = "";
    }

    /* renamed from: k0 */
    public final C19435m m137367k0() {
        File fileM204617d;
        if (C79365b.m250177d(m137335F(), this.internalLogger)) {
            fileM204617d = m137335F();
        } else {
            fileM204617d = C65400c.INSTANCE.m204617d(m137350U());
            if (!C79365b.m250177d(fileM204617d, this.internalLogger)) {
                fileM204617d = null;
            }
        }
        if (fileM204617d == null) {
            return null;
        }
        List<RawBatchEvent> listMo268142a = InterfaceC85329c.INSTANCE.m268143a(this.internalLogger, null).mo268142a(fileM204617d);
        if (listMo268142a.isEmpty()) {
            return null;
        }
        return new C75587l(this.internalLogger).mo28426a(new String(((RawBatchEvent) CollectionsKt.m123304G0(listMo268142a)).getData(), Charsets.UTF_8));
    }

    /* renamed from: l */
    public final void m137368l() {
        this.firstPartyHostHeaderTypeResolver = new C68648a(C41077t.m123590j());
        this.networkInfoProvider = new C72512e();
        this.systemInfoProvider = new C8159h();
        this.timeProvider = new C24718f();
        this.trackingConsentProvider = new C6505b();
        this.userInfoProvider = new C27223c();
        m137371m0(new C8157f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l0 */
    public final void m137369l0(Context appContext) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        Object systemService = appContext.getSystemService("activity");
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            Iterator<T> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ActivityManager.RunningAppProcessInfo) next).pid == iMyPid) {
                    runningAppProcessInfo = next;
                    break;
                }
            }
            runningAppProcessInfo = runningAppProcessInfo;
        }
        boolean zM123810e = runningAppProcessInfo == null ? true : Intrinsics.m123810e(appContext.getPackageName(), runningAppProcessInfo.processName);
        this.isMainProcess = zM123810e;
        if (zM123810e) {
            return;
        }
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, k.f175192d, null, false, null, 56, null);
    }

    @NotNull
    /* renamed from: m */
    public final ExecutorService m137370m(@NotNull String executorContext) {
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        return this.executorServiceFactory.mo137316a(this.internalLogger, executorContext, m137382s());
    }

    /* renamed from: m0 */
    public final void m137371m0(@NotNull InterfaceC8152a interfaceC8152a) {
        Intrinsics.checkNotNullParameter(interfaceC8152a, "<set-?>");
        this.androidInfoProvider = interfaceC8152a;
    }

    @NotNull
    /* renamed from: n */
    public final ScheduledExecutorService m137372n(@NotNull String executorContext) {
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        return this.scheduledExecutorServiceFactory.mo63848a(this.internalLogger, executorContext, m137382s());
    }

    /* renamed from: n0 */
    public final void m137373n0(@NotNull BackPressureStrategy backPressureStrategy) {
        Intrinsics.checkNotNullParameter(backPressureStrategy, "<set-?>");
        this.backpressureStrategy = backPressureStrategy;
    }

    /* renamed from: o */
    public final void m137374o() {
        if (C79365b.m250177d(m137335F(), this.internalLogger)) {
            C79365b.m250176c(m137335F(), this.internalLogger);
            return;
        }
        File fileM204617d = C65400c.INSTANCE.m204617d(m137350U());
        if (C79365b.m250177d(fileM204617d, this.internalLogger)) {
            C79365b.m250176c(fileM204617d, this.internalLogger);
        }
    }

    /* renamed from: o0 */
    public final void m137375o0(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "<set-?>");
        this.okHttpClient = okHttpClient;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC8152a m137376p() {
        InterfaceC8152a interfaceC8152a = this.androidInfoProvider;
        if (interfaceC8152a != null) {
            return interfaceC8152a;
        }
        Intrinsics.m123828w("androidInfoProvider");
        return null;
    }

    /* renamed from: p0 */
    public final void m137377p0(@NotNull InterfaceExecutorServiceC43844a interfaceExecutorServiceC43844a) {
        Intrinsics.checkNotNullParameter(interfaceExecutorServiceC43844a, "<set-?>");
        this.persistenceExecutorService = interfaceExecutorServiceC43844a;
    }

    /* renamed from: q, reason: from getter */
    public final String getAppBuildId() {
        return this.appBuildId;
    }

    /* renamed from: q0 */
    public final void m137379q0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkVersion = str;
    }

    /* renamed from: r */
    public final long m137380r() {
        return this.appStartTimeProvider.mo73364b();
    }

    /* renamed from: r0 */
    public final void m137381r0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sourceName = str;
    }

    @NotNull
    /* renamed from: s */
    public final BackPressureStrategy m137382s() {
        BackPressureStrategy backPressureStrategy = this.backpressureStrategy;
        if (backPressureStrategy != null) {
            return backPressureStrategy;
        }
        Intrinsics.m123828w("backpressureStrategy");
        return null;
    }

    /* renamed from: s0 */
    public final void m137383s0(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<set-?>");
        this.storageDir = file;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final EnumC34188c getBatchProcessingLevel() {
        return this.batchProcessingLevel;
    }

    /* renamed from: t0 */
    public final void m137385t0(@NotNull ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        Intrinsics.checkNotNullParameter(scheduledThreadPoolExecutor, "<set-?>");
        this.uploadExecutorService = scheduledThreadPoolExecutor;
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final EnumC34189d getBatchSize() {
        return this.batchSize;
    }

    /* renamed from: u0 */
    public final void m137387u0() {
        m137385t0(new C21742e(1, "upload", this.internalLogger, m137382s()));
        m137377p0(this.executorServiceFactory.mo137316a(this.internalLogger, PlaceTypes.STORAGE, m137382s()));
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final String getClientToken() {
        return this.clientToken;
    }

    /* renamed from: v0 */
    public final void m137389v0(Context appContext, EnumC85379a consent) {
        this.trackingConsentProvider = new C6506c(consent);
        BroadcastReceiverSystemInfoProvider broadcastReceiverSystemInfoProvider = new BroadcastReceiverSystemInfoProvider(this.internalLogger);
        this.systemInfoProvider = broadcastReceiverSystemInfoProvider;
        broadcastReceiverSystemInfoProvider.register(appContext);
        m137391w0(appContext);
        m137395y0();
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final InterfaceC43732a getContextProvider() {
        return this.contextProvider;
    }

    /* renamed from: w0 */
    public final void m137391w0(Context appContext) {
        C72508a c72508a = new C72508a(new C82667j(new C65404g(m137350U(), this.trackingConsentProvider, m137343N(), InterfaceC79370g.INSTANCE.m250222a(this.internalLogger, null), new C79366c(this.internalLogger), this.internalLogger, m137364j()), m137343N(), this.internalLogger), null, this.internalLogger, 2, null);
        this.networkInfoProvider = c72508a;
        c72508a.register(appContext);
    }

    @NotNull
    /* renamed from: x */
    public final WeakReference<Context> m137392x() {
        return this.contextRef;
    }

    /* renamed from: x0 */
    public final void m137393x0(Configuration.Core configuration) {
        ConnectionSpec connectionSpecBuild;
        if (configuration.getNeedsClearTextHttp()) {
            connectionSpecBuild = ConnectionSpec.CLEARTEXT;
        } else {
            ConnectionSpec.Builder builderTlsVersions = new ConnectionSpec.Builder(ConnectionSpec.RESTRICTED_TLS).tlsVersions(TlsVersion.TLS_1_2, TlsVersion.TLS_1_3);
            CipherSuite[] cipherSuiteArr = f175140S;
            connectionSpecBuild = builderTlsVersions.cipherSuites((CipherSuite[]) Arrays.copyOf(cipherSuiteArr, cipherSuiteArr.length)).build();
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j14 = f175139R;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.callTimeout(j14, timeUnit).writeTimeout(j14, timeUnit).protocols(C41063f.m123530q(Protocol.HTTP_2, Protocol.HTTP_1_1)).connectionSpecs(C41062e.m123518e(connectionSpecBuild));
        builder.addInterceptor(new C57456f(this.internalLogger));
        if (configuration.getProxy() != null) {
            builder.proxy(configuration.getProxy());
            builder.proxyAuthenticator(configuration.getProxyAuth());
        }
        builder.dns(new C57459i(null, 0L, 3, null));
        m137375o0(builder.build());
    }

    /* renamed from: y, reason: from getter */
    public final InterfaceC34193h getCustomUploadSchedulerStrategy() {
        return this.customUploadSchedulerStrategy;
    }

    /* renamed from: y0 */
    public final void m137395y0() {
        this.userInfoProvider = new C27221a(new C82667j(new C65405h(m137350U(), this.trackingConsentProvider, m137343N(), InterfaceC79370g.INSTANCE.m250222a(this.internalLogger, null), new C79366c(this.internalLogger), this.internalLogger, m137364j()), m137343N(), this.internalLogger));
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final String getEnvName() {
        return this.envName;
    }

    /* renamed from: z0 */
    public final void m137397z0() throws InterruptedException {
        m137354Y().shutdownNow();
        m137343N().shutdownNow();
        try {
            try {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutorM137354Y = m137354Y();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                scheduledThreadPoolExecutorM137354Y.awaitTermination(1L, timeUnit);
                m137343N().awaitTermination(1L, timeUnit);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } catch (SecurityException e14) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, l.f175193d, e14, false, null, 48, null);
        }
    }
}

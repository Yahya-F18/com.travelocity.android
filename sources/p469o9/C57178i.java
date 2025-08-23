package p469o9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.view.AbstractC4126q;
import coil.memory.MemoryCache;
import coil.request.SuccessResult;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;
import p283h9.InterfaceC31556g;
import p340j9.InterfaceC36277h;
import p469o9.Parameters;
import p509p9.C59709b;
import p509p9.C59711d;
import p509p9.C59718k;
import p509p9.C59720m;
import p509p9.EnumC59712e;
import p509p9.EnumC59715h;
import p509p9.InterfaceC59717j;
import p509p9.InterfaceC59719l;
import p509p9.Size;
import p532q9.InterfaceC62110a;
import p532q9.InterfaceC62111b;
import p568r9.InterfaceC63881c;
import p600s9.C68083a;
import p600s9.InterfaceC68085c;
import p615t9.C71906d;
import p615t9.C71913k;
import p615t9.C71915m;
import xv3.AbstractC84087k0;

/* compiled from: ImageRequest.kt */
@Metadata(m122959d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bh\u0018\u00002\u00020\u0001:\u0002OSB÷\u0002\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u001c\u0010\u0016\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0018\u00010\u0013\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010$\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010&\u001a\u00020\"\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010)\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020'\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010-\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020+\u0012\u0006\u0010/\u001a\u00020+\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\b\u00108\u001a\u0004\u0018\u00010\t\u0012\b\u0010:\u001a\u0004\u0018\u000109\u0012\b\u0010<\u001a\u0004\u0018\u00010;\u0012\b\u0010=\u001a\u0004\u0018\u000109\u0012\b\u0010>\u001a\u0004\u0018\u00010;\u0012\b\u0010?\u001a\u0004\u0018\u000109\u0012\b\u0010@\u001a\u0004\u0018\u00010;\u0012\u0006\u0010B\u001a\u00020A\u0012\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u00020G2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\bH\u0010IJ\u001a\u0010K\u001a\u00020\"2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u000209H\u0016¢\u0006\u0004\bM\u0010NR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR-\u0010\u0016\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bi\u0010s\u001a\u0004\bt\u0010uR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bm\u0010v\u001a\u0004\bw\u0010xR\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006¢\u0006\f\n\u0004\bQ\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\bU\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010!\u001a\u00020 8\u0006¢\u0006\u000f\n\u0005\bw\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010#\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0005\bg\u0010\u0088\u0001R\u001a\u0010$\u001a\u00020\"8\u0006¢\u0006\u000f\n\u0006\b\u0089\u0001\u0010\u0087\u0001\u001a\u0005\bk\u0010\u0088\u0001R\u0019\u0010%\u001a\u00020\"8\u0006¢\u0006\u000e\n\u0005\be\u0010\u0087\u0001\u001a\u0005\bo\u0010\u0088\u0001R\u001b\u0010&\u001a\u00020\"8\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u0087\u0001\u001a\u0006\b\u008b\u0001\u0010\u0088\u0001R\u001b\u0010(\u001a\u00020'8\u0006¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001b\u0010)\u001a\u00020'8\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u008d\u0001\u001a\u0006\b\u008a\u0001\u0010\u008f\u0001R\u001b\u0010*\u001a\u00020'8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u008d\u0001\u001a\u0006\b\u0092\u0001\u0010\u008f\u0001R\u001a\u0010,\u001a\u00020+8\u0006¢\u0006\u000f\n\u0005\bt\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010-\u001a\u00020+8\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0093\u0001\u001a\u0006\b\u0091\u0001\u0010\u0095\u0001R\u001a\u0010.\u001a\u00020+8\u0006¢\u0006\u000f\n\u0006\b\u0094\u0001\u0010\u0093\u0001\u001a\u0005\b\u007f\u0010\u0095\u0001R\u001b\u0010/\u001a\u00020+8\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0093\u0001\u001a\u0006\b\u0097\u0001\u0010\u0095\u0001R\u001a\u00101\u001a\u0002008\u0006¢\u0006\u000f\n\u0005\b]\u0010\u0098\u0001\u001a\u0006\b\u0096\u0001\u0010\u0099\u0001R\u001a\u00103\u001a\u0002028\u0006¢\u0006\u000f\n\u0005\ba\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u00105\u001a\u0002048\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001b\u00107\u001a\u0002068\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001b\u00108\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010`\u001a\u0005\b£\u0001\u0010bR\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010<\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¦\u0001R\u0017\u0010=\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bq\u0010¥\u0001R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010¦\u0001R\u0018\u0010?\u001a\u0004\u0018\u0001098\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010¥\u0001R\u0018\u0010@\u001a\u0004\u0018\u00010;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010¦\u0001R\u001b\u0010B\u001a\u00020A8\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010§\u0001\u001a\u0006\b\u0089\u0001\u0010¨\u0001R\u001a\u0010D\u001a\u00020C8\u0006¢\u0006\u000f\n\u0005\bY\u0010©\u0001\u001a\u0006\b\u0086\u0001\u0010ª\u0001R\u0016\u0010¬\u0001\u001a\u0004\u0018\u00010;8F¢\u0006\b\u001a\u0006\b¤\u0001\u0010«\u0001R\u0016\u0010\u00ad\u0001\u001a\u0004\u0018\u00010;8F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010«\u0001R\u0016\u0010®\u0001\u001a\u0004\u0018\u00010;8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010«\u0001¨\u0006¯\u0001"}, m122960d2 = {"Lo9/i;", "", "Landroid/content/Context;", "context", "data", "Lq9/a;", "target", "Lo9/i$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcoil/memory/MemoryCache$Key;", "memoryCacheKey", "", "diskCacheKey", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Landroid/graphics/ColorSpace;", "colorSpace", "Lp9/e;", "precision", "Lkotlin/Pair;", "Lj9/h$a;", "Ljava/lang/Class;", "fetcherFactory", "Lh9/g$a;", "decoderFactory", "", "Lr9/c;", "transformations", "Ls9/c$a;", "transitionFactory", "Lokhttp3/Headers;", "headers", "Lo9/r;", C20314k.a.f69535g, "", "allowConversionToBitmap", "allowHardware", "allowRgb565", "premultipliedAlpha", "Lo9/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lxv3/k0;", "interceptorDispatcher", "fetcherDispatcher", "decoderDispatcher", "transformationDispatcher", "Landroidx/lifecycle/q;", "lifecycle", "Lp9/j;", "sizeResolver", "Lp9/h;", "scale", "Lo9/n;", "parameters", "placeholderMemoryCacheKey", "", "placeholderResId", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "errorResId", "errorDrawable", "fallbackResId", "fallbackDrawable", "Lo9/d;", "defined", "Lo9/c;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lq9/a;Lo9/i$b;Lcoil/memory/MemoryCache$Key;Ljava/lang/String;Landroid/graphics/Bitmap$Config;Landroid/graphics/ColorSpace;Lp9/e;Lkotlin/Pair;Lh9/g$a;Ljava/util/List;Ls9/c$a;Lokhttp3/Headers;Lo9/r;ZZZZLo9/b;Lo9/b;Lo9/b;Lxv3/k0;Lxv3/k0;Lxv3/k0;Lxv3/k0;Landroidx/lifecycle/q;Lp9/j;Lp9/h;Lo9/n;Lcoil/memory/MemoryCache$Key;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;Landroid/graphics/drawable/Drawable;Lo9/d;Lo9/c;)V", "Lo9/i$a;", "Q", "(Landroid/content/Context;)Lo9/i$a;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/content/Context;", "l", "()Landroid/content/Context;", "b", "Ljava/lang/Object;", "m", "()Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lq9/a;", "M", "()Lq9/a;", "d", "Lo9/i$b;", "A", "()Lo9/i$b;", "e", "Lcoil/memory/MemoryCache$Key;", "B", "()Lcoil/memory/MemoryCache$Key;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "r", "()Ljava/lang/String;", "g", "Landroid/graphics/Bitmap$Config;", "j", "()Landroid/graphics/Bitmap$Config;", "h", "Landroid/graphics/ColorSpace;", "k", "()Landroid/graphics/ColorSpace;", "i", "Lp9/e;", "H", "()Lp9/e;", "Lkotlin/Pair;", "w", "()Lkotlin/Pair;", "Lh9/g$a;", "o", "()Lh9/g$a;", "Ljava/util/List;", "O", "()Ljava/util/List;", "Ls9/c$a;", "P", "()Ls9/c$a;", "n", "Lokhttp3/Headers;", "x", "()Lokhttp3/Headers;", "Lo9/r;", "L", "()Lo9/r;", "p", "Z", "()Z", "q", "s", "I", "t", "Lo9/b;", "C", "()Lo9/b;", "u", Defaults.ABLY_VERSION_PARAM, "D", "Lxv3/k0;", "y", "()Lxv3/k0;", "z", "N", "Landroidx/lifecycle/q;", "()Landroidx/lifecycle/q;", "Lp9/j;", "K", "()Lp9/j;", "Lp9/h;", "J", "()Lp9/h;", "Lo9/n;", "E", "()Lo9/n;", "G", "F", "Ljava/lang/Integer;", "Landroid/graphics/drawable/Drawable;", "Lo9/d;", "()Lo9/d;", "Lo9/c;", "()Lo9/c;", "()Landroid/graphics/drawable/Drawable;", "placeholder", "error", "fallback", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: o9.i */
/* loaded from: classes12.dex */
public final class C57178i {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final AbstractC4126q lifecycle;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59717j sizeResolver;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final EnumC59715h scale;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Parameters parameters;

    /* renamed from: E, reason: from kotlin metadata */
    public final MemoryCache.Key placeholderMemoryCacheKey;

    /* renamed from: F, reason: from kotlin metadata */
    public final Integer placeholderResId;

    /* renamed from: G, reason: from kotlin metadata */
    public final Drawable placeholderDrawable;

    /* renamed from: H, reason: from kotlin metadata */
    public final Integer errorResId;

    /* renamed from: I, reason: from kotlin metadata */
    public final Drawable errorDrawable;

    /* renamed from: J, reason: from kotlin metadata */
    public final Integer fallbackResId;

    /* renamed from: K, reason: from kotlin metadata */
    public final Drawable fallbackDrawable;

    /* renamed from: L, reason: from kotlin metadata */
    @NotNull
    public final C57173d defined;

    /* renamed from: M, reason: from kotlin metadata */
    @NotNull
    public final C57172c defaults;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object data;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC62110a target;

    /* renamed from: d, reason: from kotlin metadata */
    public final b listener;

    /* renamed from: e, reason: from kotlin metadata */
    public final MemoryCache.Key memoryCacheKey;

    /* renamed from: f, reason: from kotlin metadata */
    public final String diskCacheKey;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Bitmap.Config bitmapConfig;

    /* renamed from: h, reason: from kotlin metadata */
    public final ColorSpace colorSpace;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final EnumC59712e precision;

    /* renamed from: j, reason: from kotlin metadata */
    public final Pair<InterfaceC36277h.a<?>, Class<?>> fetcherFactory;

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC31556g.a decoderFactory;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC63881c> transformations;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC68085c.a transitionFactory;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Headers headers;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Tags tags;

    /* renamed from: p, reason: from kotlin metadata */
    public final boolean allowConversionToBitmap;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean allowHardware;

    /* renamed from: r, reason: from kotlin metadata */
    public final boolean allowRgb565;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean premultipliedAlpha;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b memoryCachePolicy;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b diskCachePolicy;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final EnumC57171b networkCachePolicy;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 interceptorDispatcher;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 fetcherDispatcher;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 decoderDispatcher;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 transformationDispatcher;

    public /* synthetic */ C57178i(Context context, Object obj, InterfaceC62110a interfaceC62110a, b bVar, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, EnumC59712e enumC59712e, Pair pair, InterfaceC31556g.a aVar, List list, InterfaceC68085c.a aVar2, Headers headers, Tags tags, boolean z14, boolean z15, boolean z16, boolean z17, EnumC57171b enumC57171b, EnumC57171b enumC57171b2, EnumC57171b enumC57171b3, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, AbstractC84087k0 abstractC84087k03, AbstractC84087k0 abstractC84087k04, AbstractC4126q abstractC4126q, InterfaceC59717j interfaceC59717j, EnumC59715h enumC59715h, Parameters parameters, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, C57173d c57173d, C57172c c57172c, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, interfaceC62110a, bVar, key, str, config, colorSpace, enumC59712e, pair, aVar, list, aVar2, headers, tags, z14, z15, z16, z17, enumC57171b, enumC57171b2, enumC57171b3, abstractC84087k0, abstractC84087k02, abstractC84087k03, abstractC84087k04, abstractC4126q, interfaceC59717j, enumC59715h, parameters, key2, num, drawable, num2, drawable2, num3, drawable3, c57173d, c57172c);
    }

    /* renamed from: R */
    public static /* synthetic */ a m178206R(C57178i c57178i, Context context, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            context = c57178i.context;
        }
        return c57178i.m178229Q(context);
    }

    /* renamed from: A, reason: from getter */
    public final b getListener() {
        return this.listener;
    }

    /* renamed from: B, reason: from getter */
    public final MemoryCache.Key getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    @NotNull
    /* renamed from: C, reason: from getter */
    public final EnumC57171b getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    @NotNull
    /* renamed from: D, reason: from getter */
    public final EnumC57171b getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final Parameters getParameters() {
        return this.parameters;
    }

    /* renamed from: F */
    public final Drawable m178218F() {
        return C71913k.m224454c(this, this.placeholderDrawable, this.placeholderResId, this.defaults.getPlaceholder());
    }

    /* renamed from: G, reason: from getter */
    public final MemoryCache.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    @NotNull
    /* renamed from: H, reason: from getter */
    public final EnumC59712e getPrecision() {
        return this.precision;
    }

    /* renamed from: I, reason: from getter */
    public final boolean getPremultipliedAlpha() {
        return this.premultipliedAlpha;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final EnumC59715h getScale() {
        return this.scale;
    }

    @NotNull
    /* renamed from: K, reason: from getter */
    public final InterfaceC59717j getSizeResolver() {
        return this.sizeResolver;
    }

    @NotNull
    /* renamed from: L, reason: from getter */
    public final Tags getTags() {
        return this.tags;
    }

    /* renamed from: M, reason: from getter */
    public final InterfaceC62110a getTarget() {
        return this.target;
    }

    @NotNull
    /* renamed from: N, reason: from getter */
    public final AbstractC84087k0 getTransformationDispatcher() {
        return this.transformationDispatcher;
    }

    @NotNull
    /* renamed from: O */
    public final List<InterfaceC63881c> m178227O() {
        return this.transformations;
    }

    @NotNull
    /* renamed from: P, reason: from getter */
    public final InterfaceC68085c.a getTransitionFactory() {
        return this.transitionFactory;
    }

    @JvmOverloads
    @NotNull
    /* renamed from: Q */
    public final a m178229Q(@NotNull Context context) {
        return new a(this, context);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C57178i)) {
            return false;
        }
        C57178i c57178i = (C57178i) other;
        return Intrinsics.m123810e(this.context, c57178i.context) && Intrinsics.m123810e(this.data, c57178i.data) && Intrinsics.m123810e(this.target, c57178i.target) && Intrinsics.m123810e(this.listener, c57178i.listener) && Intrinsics.m123810e(this.memoryCacheKey, c57178i.memoryCacheKey) && Intrinsics.m123810e(this.diskCacheKey, c57178i.diskCacheKey) && this.bitmapConfig == c57178i.bitmapConfig && Intrinsics.m123810e(this.colorSpace, c57178i.colorSpace) && this.precision == c57178i.precision && Intrinsics.m123810e(this.fetcherFactory, c57178i.fetcherFactory) && Intrinsics.m123810e(this.decoderFactory, c57178i.decoderFactory) && Intrinsics.m123810e(this.transformations, c57178i.transformations) && Intrinsics.m123810e(this.transitionFactory, c57178i.transitionFactory) && Intrinsics.m123810e(this.headers, c57178i.headers) && Intrinsics.m123810e(this.tags, c57178i.tags) && this.allowConversionToBitmap == c57178i.allowConversionToBitmap && this.allowHardware == c57178i.allowHardware && this.allowRgb565 == c57178i.allowRgb565 && this.premultipliedAlpha == c57178i.premultipliedAlpha && this.memoryCachePolicy == c57178i.memoryCachePolicy && this.diskCachePolicy == c57178i.diskCachePolicy && this.networkCachePolicy == c57178i.networkCachePolicy && Intrinsics.m123810e(this.interceptorDispatcher, c57178i.interceptorDispatcher) && Intrinsics.m123810e(this.fetcherDispatcher, c57178i.fetcherDispatcher) && Intrinsics.m123810e(this.decoderDispatcher, c57178i.decoderDispatcher) && Intrinsics.m123810e(this.transformationDispatcher, c57178i.transformationDispatcher) && Intrinsics.m123810e(this.placeholderMemoryCacheKey, c57178i.placeholderMemoryCacheKey) && Intrinsics.m123810e(this.placeholderResId, c57178i.placeholderResId) && Intrinsics.m123810e(this.placeholderDrawable, c57178i.placeholderDrawable) && Intrinsics.m123810e(this.errorResId, c57178i.errorResId) && Intrinsics.m123810e(this.errorDrawable, c57178i.errorDrawable) && Intrinsics.m123810e(this.fallbackResId, c57178i.fallbackResId) && Intrinsics.m123810e(this.fallbackDrawable, c57178i.fallbackDrawable) && Intrinsics.m123810e(this.lifecycle, c57178i.lifecycle) && Intrinsics.m123810e(this.sizeResolver, c57178i.sizeResolver) && this.scale == c57178i.scale && Intrinsics.m123810e(this.parameters, c57178i.parameters) && Intrinsics.m123810e(this.defined, c57178i.defined) && Intrinsics.m123810e(this.defaults, c57178i.defaults);
    }

    /* renamed from: g, reason: from getter */
    public final boolean getAllowConversionToBitmap() {
        return this.allowConversionToBitmap;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getAllowHardware() {
        return this.allowHardware;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        InterfaceC62110a interfaceC62110a = this.target;
        int iHashCode2 = (iHashCode + (interfaceC62110a != null ? interfaceC62110a.hashCode() : 0)) * 31;
        b bVar = this.listener;
        int iHashCode3 = (iHashCode2 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        MemoryCache.Key key = this.memoryCacheKey;
        int iHashCode4 = (iHashCode3 + (key != null ? key.hashCode() : 0)) * 31;
        String str = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31) + this.bitmapConfig.hashCode()) * 31;
        ColorSpace colorSpace = this.colorSpace;
        int iHashCode6 = (((iHashCode5 + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31) + this.precision.hashCode()) * 31;
        Pair<InterfaceC36277h.a<?>, Class<?>> pair = this.fetcherFactory;
        int iHashCode7 = (iHashCode6 + (pair != null ? pair.hashCode() : 0)) * 31;
        InterfaceC31556g.a aVar = this.decoderFactory;
        int iHashCode8 = (((((((((((((((((((((((((((((((((((((((iHashCode7 + (aVar != null ? aVar.hashCode() : 0)) * 31) + this.transformations.hashCode()) * 31) + this.transitionFactory.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.tags.hashCode()) * 31) + Boolean.hashCode(this.allowConversionToBitmap)) * 31) + Boolean.hashCode(this.allowHardware)) * 31) + Boolean.hashCode(this.allowRgb565)) * 31) + Boolean.hashCode(this.premultipliedAlpha)) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.interceptorDispatcher.hashCode()) * 31) + this.fetcherDispatcher.hashCode()) * 31) + this.decoderDispatcher.hashCode()) * 31) + this.transformationDispatcher.hashCode()) * 31) + this.lifecycle.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.parameters.hashCode()) * 31;
        MemoryCache.Key key2 = this.placeholderMemoryCacheKey;
        int iHashCode9 = (iHashCode8 + (key2 != null ? key2.hashCode() : 0)) * 31;
        Integer num = this.placeholderResId;
        int iHashCode10 = (iHashCode9 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.placeholderDrawable;
        int iHashCode11 = (iHashCode10 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.errorResId;
        int iHashCode12 = (iHashCode11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.errorDrawable;
        int iHashCode13 = (iHashCode12 + (drawable2 != null ? drawable2.hashCode() : 0)) * 31;
        Integer num3 = this.fallbackResId;
        int iHashCode14 = (iHashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31;
        Drawable drawable3 = this.fallbackDrawable;
        return ((((iHashCode14 + (drawable3 != null ? drawable3.hashCode() : 0)) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getAllowRgb565() {
        return this.allowRgb565;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Bitmap.Config getBitmapConfig() {
        return this.bitmapConfig;
    }

    /* renamed from: k, reason: from getter */
    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final AbstractC84087k0 getDecoderDispatcher() {
        return this.decoderDispatcher;
    }

    /* renamed from: o, reason: from getter */
    public final InterfaceC31556g.a getDecoderFactory() {
        return this.decoderFactory;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final C57172c getDefaults() {
        return this.defaults;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final C57173d getDefined() {
        return this.defined;
    }

    /* renamed from: r, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final EnumC57171b getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    /* renamed from: t */
    public final Drawable m178243t() {
        return C71913k.m224454c(this, this.errorDrawable, this.errorResId, this.defaults.getError());
    }

    /* renamed from: u */
    public final Drawable m178244u() {
        return C71913k.m224454c(this, this.fallbackDrawable, this.fallbackResId, this.defaults.getFallback());
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final AbstractC84087k0 getFetcherDispatcher() {
        return this.fetcherDispatcher;
    }

    /* renamed from: w */
    public final Pair<InterfaceC36277h.a<?>, Class<?>> m178246w() {
        return this.fetcherFactory;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final Headers getHeaders() {
        return this.headers;
    }

    @NotNull
    /* renamed from: y, reason: from getter */
    public final AbstractC84087k0 getInterceptorDispatcher() {
        return this.interceptorDispatcher;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final AbstractC4126q getLifecycle() {
        return this.lifecycle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C57178i(Context context, Object obj, InterfaceC62110a interfaceC62110a, b bVar, MemoryCache.Key key, String str, Bitmap.Config config, ColorSpace colorSpace, EnumC59712e enumC59712e, Pair<? extends InterfaceC36277h.a<?>, ? extends Class<?>> pair, InterfaceC31556g.a aVar, List<? extends InterfaceC63881c> list, InterfaceC68085c.a aVar2, Headers headers, Tags tags, boolean z14, boolean z15, boolean z16, boolean z17, EnumC57171b enumC57171b, EnumC57171b enumC57171b2, EnumC57171b enumC57171b3, AbstractC84087k0 abstractC84087k0, AbstractC84087k0 abstractC84087k02, AbstractC84087k0 abstractC84087k03, AbstractC84087k0 abstractC84087k04, AbstractC4126q abstractC4126q, InterfaceC59717j interfaceC59717j, EnumC59715h enumC59715h, Parameters parameters, MemoryCache.Key key2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, Integer num3, Drawable drawable3, C57173d c57173d, C57172c c57172c) {
        this.context = context;
        this.data = obj;
        this.target = interfaceC62110a;
        this.listener = bVar;
        this.memoryCacheKey = key;
        this.diskCacheKey = str;
        this.bitmapConfig = config;
        this.colorSpace = colorSpace;
        this.precision = enumC59712e;
        this.fetcherFactory = pair;
        this.decoderFactory = aVar;
        this.transformations = list;
        this.transitionFactory = aVar2;
        this.headers = headers;
        this.tags = tags;
        this.allowConversionToBitmap = z14;
        this.allowHardware = z15;
        this.allowRgb565 = z16;
        this.premultipliedAlpha = z17;
        this.memoryCachePolicy = enumC57171b;
        this.diskCachePolicy = enumC57171b2;
        this.networkCachePolicy = enumC57171b3;
        this.interceptorDispatcher = abstractC84087k0;
        this.fetcherDispatcher = abstractC84087k02;
        this.decoderDispatcher = abstractC84087k03;
        this.transformationDispatcher = abstractC84087k04;
        this.lifecycle = abstractC4126q;
        this.sizeResolver = interfaceC59717j;
        this.scale = enumC59715h;
        this.parameters = parameters;
        this.placeholderMemoryCacheKey = key2;
        this.placeholderResId = num;
        this.placeholderDrawable = drawable;
        this.errorResId = num2;
        this.errorDrawable = drawable2;
        this.fallbackResId = num3;
        this.fallbackDrawable = drawable3;
        this.defined = c57173d;
        this.defaults = c57172c;
    }

    /* compiled from: ImageRequest.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0017¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, m122960d2 = {"Lo9/i$b;", "", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "", "d", "(Lo9/i;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo9/f;", "result", "b", "(Lo9/i;Lo9/f;)V", "Lcoil/request/SuccessResult;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/i;Lcoil/request/SuccessResult;)V", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: o9.i$b */
    public interface b {
        /* renamed from: c */
        default void mo86735c(@NotNull C57178i request) {
        }

        /* renamed from: d */
        default void mo86736d(@NotNull C57178i request) {
        }

        /* renamed from: a */
        default void mo86733a(@NotNull C57178i request, @NotNull SuccessResult result) {
        }

        /* renamed from: b */
        default void mo86734b(@NotNull C57178i request, @NotNull C57175f result) {
        }
    }

    /* compiled from: ImageRequest.kt */
    @Metadata(m122959d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010#\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020\u00002\b\b\u0001\u0010%\u001a\u00020!2\b\b\u0001\u0010&\u001a\u00020!¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020)¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0010¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020\u0013¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0015\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b?\u0010\u001cJ\u0017\u0010@\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b@\u0010\u001fJ\u0017\u0010B\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020!¢\u0006\u0004\bB\u0010$J\u0017\u0010C\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020!¢\u0006\u0004\bC\u0010$J\u0017\u0010F\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0015\u0010J\u001a\u00020\u00002\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u00002\u0006\u0010L\u001a\u00020!¢\u0006\u0004\bM\u0010$J\u0015\u0010P\u001a\u00020\u00002\u0006\u0010O\u001a\u00020N¢\u0006\u0004\bP\u0010QJ\u0015\u0010T\u001a\u00020\u00002\u0006\u0010S\u001a\u00020R¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u0006¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010XR\u0016\u0010S\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010YR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010ZR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010gR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010iR,\u0010n\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030k\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010mR\u0018\u0010p\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010oR\u001c\u0010t\u001a\b\u0012\u0004\u0012\u00020r0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010xR(\u0010|\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030l\u0012\u0004\u0012\u00020\u0001\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010{R\u0016\u0010~\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010}R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u007fR\u0019\u0010\u0081\u0001\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u007fR\u0017\u0010\u0082\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010}R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0011\u0010\u0083\u0001R\u001a\u0010\u0085\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b0\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b#\u0010\u0083\u0001R\u001b\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010\u0088\u0001R\u001b\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010\u0088\u0001R\u001b\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b-\u0010\u0088\u0001R\u001b\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u0088\u0001R\u001b\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bP\u0010\u008e\u0001R\u001a\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010_R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0093\u0001R\u001c\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0097\u0001R\u001b\u0010\u009e\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0093\u0001R\u001c\u0010 \u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u0097\u0001R\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001a\u0010/\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010ª\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¢\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¥\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010¨\u0001¨\u0006¯\u0001"}, m122960d2 = {"Lo9/i$a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "(Lo9/i;Landroid/content/Context;)V", "", "r", "()V", "q", "Landroidx/lifecycle/q;", "s", "()Landroidx/lifecycle/q;", "Lp9/j;", "u", "()Lp9/j;", "Lp9/h;", "t", "()Lp9/h;", "data", "d", "(Ljava/lang/Object;)Lo9/i$a;", "", Element.JSON_PROPERTY_KEY, "k", "(Ljava/lang/String;)Lo9/i$a;", "Lcoil/memory/MemoryCache$Key;", "j", "(Lcoil/memory/MemoryCache$Key;)Lo9/i$a;", "g", "", "size", "w", "(I)Lo9/i$a;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "x", "(II)Lo9/i$a;", "Lp9/i;", "y", "(Lp9/i;)Lo9/i$a;", "resolver", "z", "(Lp9/j;)Lo9/i$a;", "scale", Defaults.ABLY_VERSION_PARAM, "(Lp9/h;)Lo9/i$a;", "Lp9/e;", "precision", "p", "(Lp9/e;)Lo9/i$a;", "Lh9/g$a;", "factory", "e", "(Lh9/g$a;)Lo9/i$a;", "Lo9/b;", "policy", "l", "(Lo9/b;)Lo9/i$a;", "h", "o", "n", "drawableResId", "m", "i", "Lq9/a;", "target", "A", "(Lq9/a;)Lo9/i$a;", "", "enable", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Lo9/i$a;", "durationMillis", "b", "Ls9/c$a;", "transition", "B", "(Ls9/c$a;)Lo9/i$a;", "Lo9/c;", "defaults", PhoneLaunchActivity.TAG, "(Lo9/c;)Lo9/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo9/i;", "Landroid/content/Context;", "Lo9/c;", "Ljava/lang/Object;", "Lq9/a;", "Lo9/i$b;", "Lo9/i$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcoil/memory/MemoryCache$Key;", "memoryCacheKey", "Ljava/lang/String;", "diskCacheKey", "Landroid/graphics/Bitmap$Config;", "Landroid/graphics/Bitmap$Config;", "bitmapConfig", "Landroid/graphics/ColorSpace;", "Landroid/graphics/ColorSpace;", "colorSpace", "Lp9/e;", "Lkotlin/Pair;", "Lj9/h$a;", "Ljava/lang/Class;", "Lkotlin/Pair;", "fetcherFactory", "Lh9/g$a;", "decoderFactory", "", "Lr9/c;", "Ljava/util/List;", "transformations", "Ls9/c$a;", "transitionFactory", "Lokhttp3/Headers$Builder;", "Lokhttp3/Headers$Builder;", "headers", "", "Ljava/util/Map;", C20314k.a.f69535g, "Z", "allowConversionToBitmap", "Ljava/lang/Boolean;", "allowHardware", "allowRgb565", "premultipliedAlpha", "Lo9/b;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lxv3/k0;", "Lxv3/k0;", "interceptorDispatcher", "fetcherDispatcher", "decoderDispatcher", "transformationDispatcher", "Lo9/n$a;", "Lo9/n$a;", "parameters", "C", "placeholderMemoryCacheKey", "D", "Ljava/lang/Integer;", "placeholderResId", "Landroid/graphics/drawable/Drawable;", "E", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "F", "errorResId", "G", "errorDrawable", "H", "fallbackResId", "I", "fallbackDrawable", "J", "Landroidx/lifecycle/q;", "lifecycle", "K", "Lp9/j;", "sizeResolver", "L", "Lp9/h;", "M", "resolvedLifecycle", "N", "resolvedSizeResolver", "O", "resolvedScale", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o9.i$a */
    public static final class a {

        /* renamed from: A, reason: from kotlin metadata */
        public AbstractC84087k0 transformationDispatcher;

        /* renamed from: B, reason: from kotlin metadata */
        public Parameters.a parameters;

        /* renamed from: C, reason: from kotlin metadata */
        public MemoryCache.Key placeholderMemoryCacheKey;

        /* renamed from: D, reason: from kotlin metadata */
        public Integer placeholderResId;

        /* renamed from: E, reason: from kotlin metadata */
        public Drawable placeholderDrawable;

        /* renamed from: F, reason: from kotlin metadata */
        public Integer errorResId;

        /* renamed from: G, reason: from kotlin metadata */
        public Drawable errorDrawable;

        /* renamed from: H, reason: from kotlin metadata */
        public Integer fallbackResId;

        /* renamed from: I, reason: from kotlin metadata */
        public Drawable fallbackDrawable;

        /* renamed from: J, reason: from kotlin metadata */
        public AbstractC4126q lifecycle;

        /* renamed from: K, reason: from kotlin metadata */
        public InterfaceC59717j sizeResolver;

        /* renamed from: L, reason: from kotlin metadata */
        public EnumC59715h scale;

        /* renamed from: M, reason: from kotlin metadata */
        public AbstractC4126q resolvedLifecycle;

        /* renamed from: N, reason: from kotlin metadata */
        public InterfaceC59717j resolvedSizeResolver;

        /* renamed from: O, reason: from kotlin metadata */
        public EnumC59715h resolvedScale;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Context context;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public C57172c defaults;

        /* renamed from: c, reason: from kotlin metadata */
        public Object data;

        /* renamed from: d, reason: from kotlin metadata */
        public InterfaceC62110a target;

        /* renamed from: e, reason: from kotlin metadata */
        public b listener;

        /* renamed from: f, reason: from kotlin metadata */
        public MemoryCache.Key memoryCacheKey;

        /* renamed from: g, reason: from kotlin metadata */
        public String diskCacheKey;

        /* renamed from: h, reason: from kotlin metadata */
        public Bitmap.Config bitmapConfig;

        /* renamed from: i, reason: from kotlin metadata */
        public ColorSpace colorSpace;

        /* renamed from: j, reason: from kotlin metadata */
        public EnumC59712e precision;

        /* renamed from: k, reason: from kotlin metadata */
        public Pair<? extends InterfaceC36277h.a<?>, ? extends Class<?>> fetcherFactory;

        /* renamed from: l, reason: from kotlin metadata */
        public InterfaceC31556g.a decoderFactory;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public List<? extends InterfaceC63881c> transformations;

        /* renamed from: n, reason: from kotlin metadata */
        public InterfaceC68085c.a transitionFactory;

        /* renamed from: o, reason: from kotlin metadata */
        public Headers.Builder headers;

        /* renamed from: p, reason: from kotlin metadata */
        public Map<Class<?>, Object> tags;

        /* renamed from: q, reason: from kotlin metadata */
        public boolean allowConversionToBitmap;

        /* renamed from: r, reason: from kotlin metadata */
        public Boolean allowHardware;

        /* renamed from: s, reason: from kotlin metadata */
        public Boolean allowRgb565;

        /* renamed from: t, reason: from kotlin metadata */
        public boolean premultipliedAlpha;

        /* renamed from: u, reason: from kotlin metadata */
        public EnumC57171b memoryCachePolicy;

        /* renamed from: v, reason: from kotlin metadata */
        public EnumC57171b diskCachePolicy;

        /* renamed from: w, reason: from kotlin metadata */
        public EnumC57171b networkCachePolicy;

        /* renamed from: x, reason: from kotlin metadata */
        public AbstractC84087k0 interceptorDispatcher;

        /* renamed from: y, reason: from kotlin metadata */
        public AbstractC84087k0 fetcherDispatcher;

        /* renamed from: z, reason: from kotlin metadata */
        public AbstractC84087k0 decoderDispatcher;

        public a(@NotNull Context context) {
            this.context = context;
            this.defaults = C71913k.m224453b();
            this.data = null;
            this.target = null;
            this.listener = null;
            this.memoryCacheKey = null;
            this.diskCacheKey = null;
            this.bitmapConfig = null;
            this.colorSpace = null;
            this.precision = null;
            this.fetcherFactory = null;
            this.decoderFactory = null;
            this.transformations = C41063f.m123527n();
            this.transitionFactory = null;
            this.headers = null;
            this.tags = null;
            this.allowConversionToBitmap = true;
            this.allowHardware = null;
            this.allowRgb565 = null;
            this.premultipliedAlpha = true;
            this.memoryCachePolicy = null;
            this.diskCachePolicy = null;
            this.networkCachePolicy = null;
            this.interceptorDispatcher = null;
            this.fetcherDispatcher = null;
            this.decoderDispatcher = null;
            this.transformationDispatcher = null;
            this.parameters = null;
            this.placeholderMemoryCacheKey = null;
            this.placeholderResId = null;
            this.placeholderDrawable = null;
            this.errorResId = null;
            this.errorDrawable = null;
            this.fallbackResId = null;
            this.fallbackDrawable = null;
            this.lifecycle = null;
            this.sizeResolver = null;
            this.scale = null;
            this.resolvedLifecycle = null;
            this.resolvedSizeResolver = null;
            this.resolvedScale = null;
        }

        @NotNull
        /* renamed from: A */
        public final a m178250A(InterfaceC62110a target) {
            this.target = target;
            m178269r();
            return this;
        }

        @NotNull
        /* renamed from: B */
        public final a m178251B(@NotNull InterfaceC68085c.a transition) {
            this.transitionFactory = transition;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final C57178i m178252a() {
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = C57180k.f226743a;
            }
            InterfaceC62110a interfaceC62110a = this.target;
            b bVar = this.listener;
            MemoryCache.Key key = this.memoryCacheKey;
            String str = this.diskCacheKey;
            Bitmap.Config configM178172c = this.bitmapConfig;
            if (configM178172c == null) {
                configM178172c = this.defaults.getBitmapConfig();
            }
            ColorSpace colorSpace = this.colorSpace;
            EnumC59712e enumC59712eM178182m = this.precision;
            if (enumC59712eM178182m == null) {
                enumC59712eM178182m = this.defaults.getPrecision();
            }
            Pair<? extends InterfaceC36277h.a<?>, ? extends Class<?>> pair = this.fetcherFactory;
            InterfaceC31556g.a aVar = this.decoderFactory;
            List<? extends InterfaceC63881c> list = this.transformations;
            InterfaceC68085c.a aVarM178184o = this.transitionFactory;
            if (aVarM178184o == null) {
                aVarM178184o = this.defaults.getTransitionFactory();
            }
            Headers.Builder builder = this.headers;
            Headers headersM224482x = C71915m.m224482x(builder != null ? builder.build() : null);
            Map<Class<?>, ? extends Object> map = this.tags;
            Tags tagsM224481w = C71915m.m224481w(map != null ? Tags.INSTANCE.m178311a(map) : null);
            boolean z14 = this.allowConversionToBitmap;
            Boolean bool = this.allowHardware;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : this.defaults.getAllowHardware();
            Boolean bool2 = this.allowRgb565;
            boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : this.defaults.getAllowRgb565();
            boolean z15 = this.premultipliedAlpha;
            EnumC57171b enumC57171bM178179j = this.memoryCachePolicy;
            if (enumC57171bM178179j == null) {
                enumC57171bM178179j = this.defaults.getMemoryCachePolicy();
            }
            EnumC57171b enumC57171b = enumC57171bM178179j;
            EnumC57171b enumC57171bM178174e = this.diskCachePolicy;
            if (enumC57171bM178174e == null) {
                enumC57171bM178174e = this.defaults.getDiskCachePolicy();
            }
            EnumC57171b enumC57171b2 = enumC57171bM178174e;
            EnumC57171b enumC57171bM178180k = this.networkCachePolicy;
            if (enumC57171bM178180k == null) {
                enumC57171bM178180k = this.defaults.getNetworkCachePolicy();
            }
            EnumC57171b enumC57171b3 = enumC57171bM178180k;
            AbstractC84087k0 abstractC84087k0M178178i = this.interceptorDispatcher;
            if (abstractC84087k0M178178i == null) {
                abstractC84087k0M178178i = this.defaults.getInterceptorDispatcher();
            }
            AbstractC84087k0 abstractC84087k0 = abstractC84087k0M178178i;
            AbstractC84087k0 abstractC84087k0M178177h = this.fetcherDispatcher;
            if (abstractC84087k0M178177h == null) {
                abstractC84087k0M178177h = this.defaults.getFetcherDispatcher();
            }
            AbstractC84087k0 abstractC84087k02 = abstractC84087k0M178177h;
            AbstractC84087k0 abstractC84087k0M178173d = this.decoderDispatcher;
            if (abstractC84087k0M178173d == null) {
                abstractC84087k0M178173d = this.defaults.getDecoderDispatcher();
            }
            AbstractC84087k0 abstractC84087k03 = abstractC84087k0M178173d;
            AbstractC84087k0 abstractC84087k0M178183n = this.transformationDispatcher;
            if (abstractC84087k0M178183n == null) {
                abstractC84087k0M178183n = this.defaults.getTransformationDispatcher();
            }
            AbstractC84087k0 abstractC84087k04 = abstractC84087k0M178183n;
            AbstractC4126q abstractC4126qM178270s = this.lifecycle;
            if (abstractC4126qM178270s == null && (abstractC4126qM178270s = this.resolvedLifecycle) == null) {
                abstractC4126qM178270s = m178270s();
            }
            AbstractC4126q abstractC4126q = abstractC4126qM178270s;
            InterfaceC59717j interfaceC59717jM178272u = this.sizeResolver;
            if (interfaceC59717jM178272u == null && (interfaceC59717jM178272u = this.resolvedSizeResolver) == null) {
                interfaceC59717jM178272u = m178272u();
            }
            InterfaceC59717j interfaceC59717j = interfaceC59717jM178272u;
            EnumC59715h enumC59715hM178271t = this.scale;
            if (enumC59715hM178271t == null && (enumC59715hM178271t = this.resolvedScale) == null) {
                enumC59715hM178271t = m178271t();
            }
            EnumC59715h enumC59715h = enumC59715hM178271t;
            Parameters.a aVar2 = this.parameters;
            return new C57178i(context, obj, interfaceC62110a, bVar, key, str, configM178172c, colorSpace, enumC59712eM178182m, pair, aVar, list, aVarM178184o, headersM224482x, tagsM224481w, z14, zBooleanValue, zBooleanValue2, z15, enumC57171b, enumC57171b2, enumC57171b3, abstractC84087k0, abstractC84087k02, abstractC84087k03, abstractC84087k04, abstractC4126q, interfaceC59717j, enumC59715h, C71915m.m224480v(aVar2 != null ? aVar2.m178298a() : null), this.placeholderMemoryCacheKey, this.placeholderResId, this.placeholderDrawable, this.errorResId, this.errorDrawable, this.fallbackResId, this.fallbackDrawable, new C57173d(this.lifecycle, this.sizeResolver, this.scale, this.interceptorDispatcher, this.fetcherDispatcher, this.decoderDispatcher, this.transformationDispatcher, this.transitionFactory, this.precision, this.bitmapConfig, this.allowHardware, this.allowRgb565, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy), this.defaults, null);
        }

        @NotNull
        /* renamed from: b */
        public final a m178253b(int durationMillis) {
            InterfaceC68085c.a aVar;
            if (durationMillis > 0) {
                aVar = new C68083a.a(durationMillis, false, 2, null);
            } else {
                aVar = InterfaceC68085c.a.f272325b;
            }
            m178251B(aVar);
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m178254c(boolean enable) {
            return m178253b(enable ? 100 : 0);
        }

        @NotNull
        /* renamed from: d */
        public final a m178255d(Object data) {
            this.data = data;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m178256e(@NotNull InterfaceC31556g.a factory) {
            this.decoderFactory = factory;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final a m178257f(@NotNull C57172c defaults) {
            this.defaults = defaults;
            m178268q();
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a m178258g(String key) {
            this.diskCacheKey = key;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public final a m178259h(@NotNull EnumC57171b policy) {
            this.diskCachePolicy = policy;
            return this;
        }

        @NotNull
        /* renamed from: i */
        public final a m178260i(int drawableResId) {
            this.errorResId = Integer.valueOf(drawableResId);
            this.errorDrawable = null;
            return this;
        }

        @NotNull
        /* renamed from: j */
        public final a m178261j(MemoryCache.Key key) {
            this.memoryCacheKey = key;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: k */
        public final a m178262k(String key) {
            MemoryCache.Key key2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (key != null) {
                key2 = new MemoryCache.Key(key, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            }
            return m178261j(key2);
        }

        @NotNull
        /* renamed from: l */
        public final a m178263l(@NotNull EnumC57171b policy) {
            this.memoryCachePolicy = policy;
            return this;
        }

        @NotNull
        /* renamed from: m */
        public final a m178264m(int drawableResId) {
            this.placeholderResId = Integer.valueOf(drawableResId);
            this.placeholderDrawable = null;
            return this;
        }

        @NotNull
        /* renamed from: n */
        public final a m178265n(MemoryCache.Key key) {
            this.placeholderMemoryCacheKey = key;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: o */
        public final a m178266o(String key) {
            MemoryCache.Key key2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (key != null) {
                key2 = new MemoryCache.Key(key, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0);
            }
            return m178265n(key2);
        }

        @NotNull
        /* renamed from: p */
        public final a m178267p(@NotNull EnumC59712e precision) {
            this.precision = precision;
            return this;
        }

        /* renamed from: q */
        public final void m178268q() {
            this.resolvedScale = null;
        }

        /* renamed from: r */
        public final void m178269r() {
            this.resolvedLifecycle = null;
            this.resolvedSizeResolver = null;
            this.resolvedScale = null;
        }

        /* renamed from: s */
        public final AbstractC4126q m178270s() {
            InterfaceC62110a interfaceC62110a = this.target;
            AbstractC4126q abstractC4126qM224436c = C71906d.m224436c(interfaceC62110a instanceof InterfaceC62111b ? ((InterfaceC62111b) interfaceC62110a).getView().getContext() : this.context);
            return abstractC4126qM224436c == null ? C57177h.f226661b : abstractC4126qM224436c;
        }

        /* renamed from: t */
        public final EnumC59715h m178271t() {
            View view;
            InterfaceC59717j interfaceC59717j = this.sizeResolver;
            View view2 = null;
            InterfaceC59719l interfaceC59719l = interfaceC59717j instanceof InterfaceC59719l ? (InterfaceC59719l) interfaceC59717j : null;
            if (interfaceC59719l == null || (view = interfaceC59719l.getView()) == null) {
                InterfaceC62110a interfaceC62110a = this.target;
                InterfaceC62111b interfaceC62111b = interfaceC62110a instanceof InterfaceC62111b ? (InterfaceC62111b) interfaceC62110a : null;
                if (interfaceC62111b != null) {
                    view2 = interfaceC62111b.getView();
                }
            } else {
                view2 = view;
            }
            return view2 instanceof ImageView ? C71915m.m224472n((ImageView) view2) : EnumC59715h.FIT;
        }

        /* renamed from: u */
        public final InterfaceC59717j m178272u() {
            ImageView.ScaleType scaleType;
            InterfaceC62110a interfaceC62110a = this.target;
            if (!(interfaceC62110a instanceof InterfaceC62111b)) {
                return new C59711d(this.context);
            }
            View view = ((InterfaceC62111b) interfaceC62110a).getView();
            return ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? C59718k.m186682a(Size.f237228d) : C59720m.m186689b(view, false, 2, null);
        }

        @NotNull
        /* renamed from: v */
        public final a m178273v(@NotNull EnumC59715h scale) {
            this.scale = scale;
            return this;
        }

        @NotNull
        /* renamed from: w */
        public final a m178274w(int size) {
            return m178275x(size, size);
        }

        @NotNull
        /* renamed from: x */
        public final a m178275x(int width, int height) {
            return m178276y(C59709b.m186673a(width, height));
        }

        @NotNull
        /* renamed from: y */
        public final a m178276y(@NotNull Size size) {
            return m178277z(C59718k.m186682a(size));
        }

        @NotNull
        /* renamed from: z */
        public final a m178277z(@NotNull InterfaceC59717j resolver) {
            this.sizeResolver = resolver;
            m178269r();
            return this;
        }

        @JvmOverloads
        public a(@NotNull C57178i c57178i, @NotNull Context context) {
            this.context = context;
            this.defaults = c57178i.getDefaults();
            this.data = c57178i.getData();
            this.target = c57178i.getTarget();
            this.listener = c57178i.getListener();
            this.memoryCacheKey = c57178i.getMemoryCacheKey();
            this.diskCacheKey = c57178i.getDiskCacheKey();
            this.bitmapConfig = c57178i.getDefined().getBitmapConfig();
            this.colorSpace = c57178i.getColorSpace();
            this.precision = c57178i.getDefined().getPrecision();
            this.fetcherFactory = c57178i.m178246w();
            this.decoderFactory = c57178i.getDecoderFactory();
            this.transformations = c57178i.m178227O();
            this.transitionFactory = c57178i.getDefined().getTransitionFactory();
            this.headers = c57178i.getHeaders().newBuilder();
            this.tags = C41077t.m123589B(c57178i.getTags().m178310a());
            this.allowConversionToBitmap = c57178i.getAllowConversionToBitmap();
            this.allowHardware = c57178i.getDefined().getAllowHardware();
            this.allowRgb565 = c57178i.getDefined().getAllowRgb565();
            this.premultipliedAlpha = c57178i.getPremultipliedAlpha();
            this.memoryCachePolicy = c57178i.getDefined().getMemoryCachePolicy();
            this.diskCachePolicy = c57178i.getDefined().getDiskCachePolicy();
            this.networkCachePolicy = c57178i.getDefined().getNetworkCachePolicy();
            this.interceptorDispatcher = c57178i.getDefined().getInterceptorDispatcher();
            this.fetcherDispatcher = c57178i.getDefined().getFetcherDispatcher();
            this.decoderDispatcher = c57178i.getDefined().getDecoderDispatcher();
            this.transformationDispatcher = c57178i.getDefined().getTransformationDispatcher();
            this.parameters = c57178i.getParameters().m178296k();
            this.placeholderMemoryCacheKey = c57178i.getPlaceholderMemoryCacheKey();
            this.placeholderResId = c57178i.placeholderResId;
            this.placeholderDrawable = c57178i.placeholderDrawable;
            this.errorResId = c57178i.errorResId;
            this.errorDrawable = c57178i.errorDrawable;
            this.fallbackResId = c57178i.fallbackResId;
            this.fallbackDrawable = c57178i.fallbackDrawable;
            this.lifecycle = c57178i.getDefined().getLifecycle();
            this.sizeResolver = c57178i.getDefined().getSizeResolver();
            this.scale = c57178i.getDefined().getScale();
            if (c57178i.getContext() == context) {
                this.resolvedLifecycle = c57178i.getLifecycle();
                this.resolvedSizeResolver = c57178i.getSizeResolver();
                this.resolvedScale = c57178i.getScale();
            } else {
                this.resolvedLifecycle = null;
                this.resolvedSizeResolver = null;
                this.resolvedScale = null;
            }
        }
    }
}

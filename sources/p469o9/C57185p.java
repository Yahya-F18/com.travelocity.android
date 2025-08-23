package p469o9;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.view.AbstractC4126q;
import coil.request.NullRequestDataException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p509p9.AbstractC59710c;
import p509p9.EnumC59715h;
import p509p9.Size;
import p532q9.InterfaceC62110a;
import p532q9.InterfaceC62111b;
import p615t9.C71903a;
import p615t9.C71910h;
import p615t9.C71913k;
import p615t9.C71915m;
import p615t9.ComponentCallbacks2C71923u;
import p615t9.InterfaceC71918p;
import p615t9.InterfaceC71921s;
import xv3.InterfaceC84046b2;

/* compiled from: RequestService.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+¨\u0006-"}, m122960d2 = {"Lo9/p;", "", "Lg9/e;", "imageLoader", "Lt9/u;", "systemCallbacks", "Lt9/s;", "logger", "<init>", "(Lg9/e;Lt9/u;Lt9/s;)V", "Lo9/i;", "initialRequest", "Lxv3/b2;", "job", "Lo9/o;", "g", "(Lo9/i;Lxv3/b2;)Lo9/o;", ReqResponseLog.KEY_REQUEST, "", "throwable", "Lo9/f;", "b", "(Lo9/i;Ljava/lang/Throwable;)Lo9/f;", "Lp9/i;", "size", "Lo9/m;", PhoneLaunchActivity.TAG, "(Lo9/i;Lp9/i;)Lo9/m;", "Landroid/graphics/Bitmap$Config;", "requestedConfig", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo9/i;Landroid/graphics/Bitmap$Config;)Z", UrlParamsAndKeys.optionsParam, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo9/m;)Z", "d", "(Lo9/i;Lp9/i;)Z", "e", "(Lo9/i;)Z", "Lg9/e;", "Lt9/u;", "Lt9/p;", "Lt9/p;", "hardwareBitmapService", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o9.p */
/* loaded from: classes12.dex */
public final class C57185p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29139e imageLoader;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ComponentCallbacks2C71923u systemCallbacks;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71918p hardwareBitmapService;

    public C57185p(@NotNull InterfaceC29139e interfaceC29139e, @NotNull ComponentCallbacks2C71923u componentCallbacks2C71923u, InterfaceC71921s interfaceC71921s) {
        this.imageLoader = interfaceC29139e;
        this.systemCallbacks = componentCallbacks2C71923u;
        this.hardwareBitmapService = C71910h.m224448a(interfaceC71921s);
    }

    /* renamed from: a */
    public final boolean m178302a(@NotNull C57182m options) {
        return !C71903a.m224429d(options.getConfig()) || this.hardwareBitmapService.getAllowHardware();
    }

    @NotNull
    /* renamed from: b */
    public final C57175f m178303b(@NotNull C57178i request, @NotNull Throwable throwable) {
        Drawable drawableM178243t;
        if (!(throwable instanceof NullRequestDataException) || (drawableM178243t = request.m178244u()) == null) {
            drawableM178243t = request.m178243t();
        }
        return new C57175f(drawableM178243t, request, throwable);
    }

    /* renamed from: c */
    public final boolean m178304c(@NotNull C57178i request, @NotNull Bitmap.Config requestedConfig) {
        if (!C71903a.m224429d(requestedConfig)) {
            return true;
        }
        if (!request.getAllowHardware()) {
            return false;
        }
        InterfaceC62110a target = request.getTarget();
        if (target instanceof InterfaceC62111b) {
            View view = ((InterfaceC62111b) target).getView();
            if (view.isAttachedToWindow() && !view.isHardwareAccelerated()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    public final boolean m178305d(C57178i request, Size size) {
        return m178304c(request, request.getBitmapConfig()) && this.hardwareBitmapService.mo224489a(size);
    }

    /* renamed from: e */
    public final boolean m178306e(C57178i request) {
        return request.m178227O().isEmpty() || ArraysKt___ArraysKt.m123221O(C71915m.m224473o(), request.getBitmapConfig());
    }

    @NotNull
    /* renamed from: f */
    public final C57182m m178307f(@NotNull C57178i request, @NotNull Size size) {
        Bitmap.Config bitmapConfig = (m178306e(request) && m178305d(request, size)) ? request.getBitmapConfig() : Bitmap.Config.ARGB_8888;
        EnumC57171b networkCachePolicy = this.systemCallbacks.get_isOnline() ? request.getNetworkCachePolicy() : EnumC57171b.DISABLED;
        boolean z14 = request.getAllowRgb565() && request.m178227O().isEmpty() && bitmapConfig != Bitmap.Config.ALPHA_8;
        AbstractC59710c abstractC59710cM186681d = size.m186681d();
        AbstractC59710c.b bVar = AbstractC59710c.b.f237215a;
        return new C57182m(request.getContext(), bitmapConfig, request.getColorSpace(), size, (Intrinsics.m123810e(abstractC59710cM186681d, bVar) || Intrinsics.m123810e(size.m186680c(), bVar)) ? EnumC59715h.FIT : request.getScale(), C71913k.m224452a(request), z14, request.getPremultipliedAlpha(), request.getDiskCacheKey(), request.getHeaders(), request.getCom.salesforce.marketingcloud.storage.db.k.a.g java.lang.String(), request.getParameters(), request.getMemoryCachePolicy(), request.getDiskCachePolicy(), networkCachePolicy);
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC57184o m178308g(@NotNull C57178i initialRequest, @NotNull InterfaceC84046b2 job) {
        AbstractC4126q lifecycle = initialRequest.getLifecycle();
        InterfaceC62110a target = initialRequest.getTarget();
        return target instanceof InterfaceC62111b ? new C57189t(this.imageLoader, initialRequest, (InterfaceC62111b) target, lifecycle, job) : new C57170a(lifecycle, job);
    }
}

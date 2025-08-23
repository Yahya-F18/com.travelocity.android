package p340j9;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.C31568s;
import p283h9.C31569t;
import p283h9.EnumC31553d;
import p340j9.InterfaceC36277h;
import p469o9.C57182m;
import p615t9.C71906d;
import p615t9.C71915m;
import p615t9.C71917o;

/* compiled from: ResourceUriFetcher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0002\f\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m122960d2 = {"Lj9/k;", "Lj9/h;", "Landroid/net/Uri;", "data", "Lo9/m;", UrlParamsAndKeys.optionsParam, "<init>", "(Landroid/net/Uri;Lo9/m;)V", "Lj9/g;", "fetch", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;)Ljava/lang/Void;", "Landroid/net/Uri;", "b", "Lo9/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j9.k */
/* loaded from: classes12.dex */
public final class C36280k implements InterfaceC36277h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Uri data;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* compiled from: ResourceUriFetcher.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lj9/k$b;", "Lj9/h$a;", "Landroid/net/Uri;", "<init>", "()V", "data", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Z", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lj9/h;", "b", "(Landroid/net/Uri;Lo9/m;Lg9/e;)Lj9/h;", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: j9.k$b */
    public static final class b implements InterfaceC36277h.a<Uri> {
        /* renamed from: c */
        private final boolean m108497c(Uri data) {
            return Intrinsics.m123810e(data.getScheme(), "android.resource");
        }

        @Override // p340j9.InterfaceC36277h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC36277h mo108466a(@NotNull Uri data, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (m108497c(data)) {
                return new C36280k(data, options);
            }
            return null;
        }
    }

    public C36280k(@NotNull Uri uri, @NotNull C57182m c57182m) {
        this.data = uri;
        this.options = c57182m;
    }

    /* renamed from: a */
    public final Void m108496a(Uri data) {
        throw new IllegalStateException("Invalid android.resource URI: " + data);
    }

    @Override // p340j9.InterfaceC36277h
    public Object fetch(@NotNull Continuation<? super AbstractC36276g> continuation) throws Resources.NotFoundException {
        Integer intOrNull;
        String authority = this.data.getAuthority();
        if (authority != null) {
            if (StringsKt.m130339n0(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) CollectionsKt.m123306I0(this.data.getPathSegments());
                if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    m108496a(this.data);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = intOrNull.intValue();
                Context context = this.options.getContext();
                Resources resources = Intrinsics.m123810e(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strM224468j = C71915m.m224468j(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.m130347r0(charSequence, '/', 0, false, 6, null), charSequence.length()).toString());
                if (!Intrinsics.m123810e(strM224468j, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new C36281l(C31568s.m93788b(Okio.buffer(Okio.source(resources.openRawResource(iIntValue, typedValue2))), context, new C31569t(authority, iIntValue, typedValue2.density)), strM224468j, EnumC31553d.DISK);
                }
                Drawable drawableM224434a = Intrinsics.m123810e(authority, context.getPackageName()) ? C71906d.m224434a(context, iIntValue) : C71906d.m224437d(context, resources, iIntValue);
                boolean zM224479u = C71915m.m224479u(drawableM224434a);
                if (zM224479u) {
                    drawableM224434a = new BitmapDrawable(context.getResources(), C71917o.f288327a.m224486a(drawableM224434a, this.options.getConfig(), this.options.getSize(), this.options.getScale(), this.options.getAllowInexactSize()));
                }
                return new C36275f(drawableM224434a, zM224479u, EnumC31553d.DISK);
            }
        }
        m108496a(this.data);
        throw new KotlinNothingValueException();
    }
}

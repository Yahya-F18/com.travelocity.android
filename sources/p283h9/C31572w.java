package p283h9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import com.caverock.androidsvg.SVGParseException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import p265g9.InterfaceC29139e;
import p283h9.InterfaceC31556g;
import p340j9.C36281l;
import p469o9.C57182m;
import p469o9.C57186q;
import p509p9.C59709b;
import p509p9.EnumC59715h;
import p509p9.Size;
import p615t9.C71914l;
import xv3.C84144y1;
import ze0.C87148f;
import ze0.C87149g;

/* compiled from: SvgDecoder.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0002\u000b\u0016B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u00122\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, m122960d2 = {"Lh9/w;", "Lh9/g;", "Lh9/r;", "source", "Lo9/m;", UrlParamsAndKeys.optionsParam, "", "useViewBoundsAsIntrinsicSize", "<init>", "(Lh9/r;Lo9/m;Z)V", "Lh9/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "srcWidth", "srcHeight", "Lp9/h;", "scale", "Lkotlin/Pair;", "e", "(FFLp9/h;)Lkotlin/Pair;", "Lh9/r;", "b", "Lo9/m;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "d", "coil-svg_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h9.w */
/* loaded from: classes12.dex */
public final class C31572w implements InterfaceC31556g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC31567r source;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C57182m options;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean useViewBoundsAsIntrinsicSize;

    /* compiled from: SvgDecoder.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lh9/w$b;", "Lh9/g$a;", "", "useViewBoundsAsIntrinsicSize", "<init>", "(Z)V", "Lj9/l;", "result", "Lo9/m;", UrlParamsAndKeys.optionsParam, "Lg9/e;", "imageLoader", "Lh9/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj9/l;Lo9/m;Lg9/e;)Lh9/g;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "(Lj9/l;)Z", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "coil-svg_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.w$b */
    public static final class b implements InterfaceC31556g.a {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean useViewBoundsAsIntrinsicSize;

        @JvmOverloads
        public b() {
            this(false, 1, null);
        }

        @Override // p283h9.InterfaceC31556g.a
        /* renamed from: a */
        public InterfaceC31556g mo93742a(@NotNull C36281l result, @NotNull C57182m options, @NotNull InterfaceC29139e imageLoader) {
            if (m93802b(result)) {
                return new C31572w(result.getSource(), options, this.useViewBoundsAsIntrinsicSize);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m93802b(C36281l result) {
            return Intrinsics.m123810e(result.getMimeType(), "image/svg+xml") || C31571v.m93796a(C31555f.f118528a, result.getSource().mo93764d());
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof b) && this.useViewBoundsAsIntrinsicSize == ((b) other).useViewBoundsAsIntrinsicSize;
        }

        public int hashCode() {
            return Boolean.hashCode(this.useViewBoundsAsIntrinsicSize);
        }

        @JvmOverloads
        public b(boolean z14) {
            this.useViewBoundsAsIntrinsicSize = z14;
        }

        public /* synthetic */ b(boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? true : z14);
        }
    }

    /* compiled from: SvgDecoder.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lh9/e;", "g", "()Lh9/e;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: h9.w$c */
    public static final class c extends Lambda implements Function0<C31554e> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C31554e invoke() throws SVGParseException {
            float fM273534h;
            float fM273532f;
            int iM114355d;
            int iM114355d2;
            BufferedSource bufferedSourceMo93764d = C31572w.this.source.mo93764d();
            try {
                C87149g c87149gM273525l = C87149g.m273525l(bufferedSourceMo93764d.inputStream());
                CloseableKt.m123703a(bufferedSourceMo93764d, null);
                RectF rectFM273533g = c87149gM273525l.m273533g();
                if (!C31572w.this.getUseViewBoundsAsIntrinsicSize() || rectFM273533g == null) {
                    fM273534h = c87149gM273525l.m273534h();
                    fM273532f = c87149gM273525l.m273532f();
                } else {
                    fM273534h = rectFM273533g.width();
                    fM273532f = rectFM273533g.height();
                }
                C31572w c31572w = C31572w.this;
                Pair pairM93800e = c31572w.m93800e(fM273534h, fM273532f, c31572w.options.getScale());
                float fFloatValue = ((Number) pairM93800e.m122967a()).floatValue();
                float fFloatValue2 = ((Number) pairM93800e.m122968b()).floatValue();
                if (fM273534h <= 0.0f || fM273532f <= 0.0f) {
                    iM114355d = C38171b.m114355d(fFloatValue);
                    iM114355d2 = C38171b.m114355d(fFloatValue2);
                } else {
                    float fM93751d = C31555f.m93751d(fM273534h, fM273532f, fFloatValue, fFloatValue2, C31572w.this.options.getScale());
                    iM114355d = (int) (fM93751d * fM273534h);
                    iM114355d2 = (int) (fM93751d * fM273532f);
                }
                if (rectFM273533g == null && fM273534h > 0.0f && fM273532f > 0.0f) {
                    c87149gM273525l.m273547w(0.0f, 0.0f, fM273534h, fM273532f);
                }
                c87149gM273525l.m273549y("100%");
                c87149gM273525l.m273546v("100%");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM114355d, iM114355d2, C71914l.m224458d(C31572w.this.options.getConfig()));
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
                String strM178309a = C57186q.m178309a(C31572w.this.options.getParameters());
                c87149gM273525l.m273539o(new Canvas(bitmapCreateBitmap), strM178309a != null ? new C87148f().m273516a(strM178309a) : null);
                return new C31554e(new BitmapDrawable(C31572w.this.options.getContext().getResources(), bitmapCreateBitmap), true);
            } finally {
            }
        }
    }

    @JvmOverloads
    public C31572w(@NotNull AbstractC31567r abstractC31567r, @NotNull C57182m c57182m, boolean z14) {
        this.source = abstractC31567r;
        this.options = c57182m;
        this.useViewBoundsAsIntrinsicSize = z14;
    }

    @Override // p283h9.InterfaceC31556g
    /* renamed from: a */
    public Object mo93737a(@NotNull Continuation<? super C31554e> continuation) {
        return C84144y1.m264766c(null, new c(), continuation, 1, null);
    }

    /* renamed from: e */
    public final Pair<Float, Float> m93800e(float srcWidth, float srcHeight, EnumC59715h scale) {
        if (!C59709b.m186674b(this.options.getSize())) {
            Size size = this.options.getSize();
            return TuplesKt.m122991a(Float.valueOf(C71914l.m224457c(size.getWidth(), scale)), Float.valueOf(C71914l.m224457c(size.getHeight(), scale)));
        }
        if (srcWidth <= 0.0f) {
            srcWidth = 512.0f;
        }
        if (srcHeight <= 0.0f) {
            srcHeight = 512.0f;
        }
        return TuplesKt.m122991a(Float.valueOf(srcWidth), Float.valueOf(srcHeight));
    }

    /* renamed from: f, reason: from getter */
    public final boolean getUseViewBoundsAsIntrinsicSize() {
        return this.useViewBoundsAsIntrinsicSize;
    }
}

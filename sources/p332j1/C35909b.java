package p332j1;

import android.R;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidVectorResources.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bI\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000eR\u001a\u0010\u001b\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\f\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001e\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010!\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\f\u001a\u0004\b \u0010\u000eR\u001a\u0010#\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b\f\u0010\u000eR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010'\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010)\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010*\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010,\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010.\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b\"\u0010\u000eR\u001a\u00100\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b$\u0010\u000eR\u001a\u00102\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\f\u001a\u0004\b&\u0010\u000eR\u001a\u00104\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b(\u0010\u000eR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b+\u0010\bR\u001a\u00108\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b-\u0010\u000eR\u001a\u0010:\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b9\u0010\f\u001a\u0004\b/\u0010\u000eR\u001a\u0010<\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b1\u0010\u000eR\u001a\u0010>\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b=\u0010\f\u001a\u0004\b3\u0010\u000eR\u001a\u0010@\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b?\u0010\f\u001a\u0004\b5\u0010\u000eR\u001a\u0010B\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\b7\u0010\u000eR\u001a\u0010D\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bC\u0010\f\u001a\u0004\b9\u0010\u000eR\u001a\u0010F\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010\f\u001a\u0004\b;\u0010\u000eR\u001a\u0010H\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\b=\u0010\u000eR\u001a\u0010I\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b?\u0010\u000eR\u001a\u0010J\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\bA\u0010\u000eR\u001a\u0010K\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\bE\u0010\u000eR\u001a\u0010L\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\f\u001a\u0004\bG\u0010\u000eR\u001a\u0010M\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b \u0010\f\u001a\u0004\bC\u0010\u000eR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001a\u0010P\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bO\u0010\f\u001a\u0004\b\u000b\u0010\u000eR\u001a\u0010R\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\bQ\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006S"}, m122960d2 = {"Lj1/b;", "", "<init>", "()V", "", "b", "[I", "F", "()[I", "STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getSTYLEABLE_VECTOR_DRAWABLE_ALPHA", "()I", "STYLEABLE_VECTOR_DRAWABLE_ALPHA", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED", "e", "n", "STYLEABLE_VECTOR_DRAWABLE_HEIGHT", PhoneLaunchActivity.TAG, "D", "STYLEABLE_VECTOR_DRAWABLE_TINT", "g", "E", "STYLEABLE_VECTOR_DRAWABLE_TINT_MODE", "h", "G", "STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT", "i", "H", "STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH", "j", "STYLEABLE_VECTOR_DRAWABLE_WIDTH", "k", "STYLEABLE_VECTOR_DRAWABLE_GROUP", "l", "STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME", "m", "STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X", "STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y", "o", "STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION", "p", "STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X", "q", "STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y", "r", "STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X", "s", "STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y", "t", "STYLEABLE_VECTOR_DRAWABLE_PATH", "u", "STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA", Defaults.ABLY_VERSION_PARAM, "STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR", "w", "STYLEABLE_VECTOR_DRAWABLE_PATH_NAME", "x", "STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA", "y", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA", "z", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR", "A", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP", "B", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN", "C", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT", "STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START", "STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH", "J", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME", "K", "STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: j1.b */
/* loaded from: classes.dex */
public final class C35909b {

    /* renamed from: J, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME = 0;

    /* renamed from: l, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME = 0;

    /* renamed from: w, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_NAME = 0;

    /* renamed from: a */
    @NotNull
    public static final C35909b f137553a = new C35909b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final int[] STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: c, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_ALPHA = 4;

    /* renamed from: d, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED = 5;

    /* renamed from: e, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_HEIGHT = 2;

    /* renamed from: f, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_TINT = 1;

    /* renamed from: g, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_TINT_MODE = 6;

    /* renamed from: h, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH = 7;

    /* renamed from: j, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_WIDTH = 3;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final int[] STYLEABLE_VECTOR_DRAWABLE_GROUP = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: m, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X = 1;

    /* renamed from: n, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y = 2;

    /* renamed from: o, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION = 5;

    /* renamed from: p, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X = 3;

    /* renamed from: q, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y = 4;

    /* renamed from: r, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X = 6;

    /* renamed from: s, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y = 7;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final int[] STYLEABLE_VECTOR_DRAWABLE_PATH = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: u, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA = 12;

    /* renamed from: v, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR = 1;

    /* renamed from: x, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA = 2;

    /* renamed from: y, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA = 11;

    /* renamed from: z, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR = 3;

    /* renamed from: A, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP = 8;

    /* renamed from: B, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN = 9;

    /* renamed from: C, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT = 10;

    /* renamed from: D, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH = 4;

    /* renamed from: E, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END = 6;

    /* renamed from: F, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET = 7;

    /* renamed from: G, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START = 5;

    /* renamed from: H, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE = 13;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final int[] STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH = {R.attr.name, R.attr.pathData};

    /* renamed from: K, reason: from kotlin metadata */
    public static final int STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA = 1;

    /* renamed from: L */
    public static final int f137552L = 8;

    /* renamed from: A */
    public final int m107358A() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_FILLTYPE;
    }

    /* renamed from: B */
    public final int m107359B() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_OFFSET;
    }

    /* renamed from: C */
    public final int m107360C() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_START;
    }

    /* renamed from: D */
    public final int m107361D() {
        return STYLEABLE_VECTOR_DRAWABLE_TINT;
    }

    /* renamed from: E */
    public final int m107362E() {
        return STYLEABLE_VECTOR_DRAWABLE_TINT_MODE;
    }

    @NotNull
    /* renamed from: F */
    public final int[] m107363F() {
        return STYLEABLE_VECTOR_DRAWABLE_TYPE_ARRAY;
    }

    /* renamed from: G */
    public final int m107364G() {
        return STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_HEIGHT;
    }

    /* renamed from: H */
    public final int m107365H() {
        return STYLEABLE_VECTOR_DRAWABLE_VIEWPORT_WIDTH;
    }

    /* renamed from: I */
    public final int m107366I() {
        return STYLEABLE_VECTOR_DRAWABLE_WIDTH;
    }

    /* renamed from: a */
    public final int m107367a() {
        return STYLEABLE_VECTOR_DRAWABLE_AUTO_MIRRORED;
    }

    @NotNull
    /* renamed from: b */
    public final int[] m107368b() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH;
    }

    /* renamed from: c */
    public final int m107369c() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_NAME;
    }

    /* renamed from: d */
    public final int m107370d() {
        return STYLEABLE_VECTOR_DRAWABLE_CLIP_PATH_PATH_DATA;
    }

    @NotNull
    /* renamed from: e */
    public final int[] m107371e() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP;
    }

    /* renamed from: f */
    public final int m107372f() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_NAME;
    }

    /* renamed from: g */
    public final int m107373g() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_X;
    }

    /* renamed from: h */
    public final int m107374h() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_PIVOT_Y;
    }

    /* renamed from: i */
    public final int m107375i() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_ROTATION;
    }

    /* renamed from: j */
    public final int m107376j() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_X;
    }

    /* renamed from: k */
    public final int m107377k() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_SCALE_Y;
    }

    /* renamed from: l */
    public final int m107378l() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_X;
    }

    /* renamed from: m */
    public final int m107379m() {
        return STYLEABLE_VECTOR_DRAWABLE_GROUP_TRANSLATE_Y;
    }

    /* renamed from: n */
    public final int m107380n() {
        return STYLEABLE_VECTOR_DRAWABLE_HEIGHT;
    }

    @NotNull
    /* renamed from: o */
    public final int[] m107381o() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH;
    }

    /* renamed from: p */
    public final int m107382p() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_ALPHA;
    }

    /* renamed from: q */
    public final int m107383q() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_FILL_COLOR;
    }

    /* renamed from: r */
    public final int m107384r() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_NAME;
    }

    /* renamed from: s */
    public final int m107385s() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_PATH_DATA;
    }

    /* renamed from: t */
    public final int m107386t() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_ALPHA;
    }

    /* renamed from: u */
    public final int m107387u() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_COLOR;
    }

    /* renamed from: v */
    public final int m107388v() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_CAP;
    }

    /* renamed from: w */
    public final int m107389w() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_LINE_JOIN;
    }

    /* renamed from: x */
    public final int m107390x() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_MITER_LIMIT;
    }

    /* renamed from: y */
    public final int m107391y() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_STROKE_WIDTH;
    }

    /* renamed from: z */
    public final int m107392z() {
        return STYLEABLE_VECTOR_DRAWABLE_PATH_TRIM_PATH_END;
    }
}

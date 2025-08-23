package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import io.ably.lib.transport.Defaults;
import kotlin.C7391h0;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42773v;
import p396l2.C42774w;

/* compiled from: TypeScaleTokens.kt */
@Metadata(m122959d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0003\b\u0090\u0001\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u001d\u0010\u0010\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001d\u0010\u0012\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001d\u0010\u001b\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0018\u0010\rR\u001d\u0010\u001d\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001a\u0010\rR\u001d\u0010\u001f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\rR\u0017\u0010!\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b \u0010\bR\u001d\u0010%\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b\"\u0010\rR\u001d\u0010'\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010\rR\u001d\u0010)\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b&\u0010\rR\u0017\u0010+\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b(\u0010\u0016R\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b*\u0010\bR\u001d\u0010/\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b.\u0010\f\u001a\u0004\b,\u0010\rR\u001d\u00101\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b.\u0010\rR\u001d\u00103\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b0\u0010\rR\u0017\u00105\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b4\u0010\u0015\u001a\u0004\b2\u0010\u0016R\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b4\u0010\bR\u001d\u00109\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b6\u0010\rR\u001d\u0010;\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b:\u0010\f\u001a\u0004\b8\u0010\rR\u001d\u0010=\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b<\u0010\f\u001a\u0004\b:\u0010\rR\u0017\u0010?\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b>\u0010\u0015\u001a\u0004\b<\u0010\u0016R\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b>\u0010\bR\u001d\u0010C\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010\f\u001a\u0004\b@\u0010\rR\u001d\u0010E\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\bB\u0010\rR\u001d\u0010G\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bF\u0010\f\u001a\u0004\bD\u0010\rR\u0017\u0010I\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bH\u0010\u0015\u001a\u0004\bF\u0010\u0016R\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bH\u0010\bR\u001d\u0010M\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bL\u0010\f\u001a\u0004\bJ\u0010\rR\u001d\u0010O\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bN\u0010\f\u001a\u0004\bL\u0010\rR\u001d\u0010Q\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bP\u0010\f\u001a\u0004\bN\u0010\rR\u0017\u0010R\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\bP\u0010\u0016R\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010V\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bU\u0010\f\u001a\u0004\bS\u0010\rR\u001d\u0010X\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bW\u0010\f\u001a\u0004\bU\u0010\rR\u001d\u0010Z\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bY\u0010\f\u001a\u0004\bW\u0010\rR\u0017\u0010\\\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b[\u0010\u0015\u001a\u0004\bY\u0010\u0016R\u0017\u0010^\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b]\u0010\u0006\u001a\u0004\b[\u0010\bR\u001d\u0010`\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b_\u0010\f\u001a\u0004\b]\u0010\rR\u001d\u0010b\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\ba\u0010\f\u001a\u0004\b_\u0010\rR\u001d\u0010d\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bc\u0010\f\u001a\u0004\ba\u0010\rR\u0017\u0010f\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\be\u0010\u0015\u001a\u0004\bc\u0010\u0016R\u0017\u0010h\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bg\u0010\u0006\u001a\u0004\be\u0010\bR\u001d\u0010j\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bi\u0010\f\u001a\u0004\bg\u0010\rR\u001d\u0010l\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bk\u0010\f\u001a\u0004\bi\u0010\rR\u001d\u0010n\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bm\u0010\f\u001a\u0004\bk\u0010\rR\u0017\u0010p\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bo\u0010\u0015\u001a\u0004\bm\u0010\u0016R\u0017\u0010r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bq\u0010\u0006\u001a\u0004\bo\u0010\bR\u001d\u0010t\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bs\u0010\f\u001a\u0004\bq\u0010\rR\u001d\u0010v\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bu\u0010\f\u001a\u0004\bs\u0010\rR\u001d\u0010x\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bw\u0010\f\u001a\u0004\bu\u0010\rR\u0017\u0010z\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\by\u0010\u0015\u001a\u0004\bw\u0010\u0016R\u0017\u0010|\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010\u0006\u001a\u0004\by\u0010\bR\u001d\u0010~\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b}\u0010\f\u001a\u0004\b{\u0010\rR\u001e\u0010\u0080\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u007f\u0010\f\u001a\u0004\b}\u0010\rR\u001f\u0010\u0082\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\r\n\u0005\b\u0081\u0001\u0010\f\u001a\u0004\b\u007f\u0010\rR\u001a\u0010\u0084\u0001\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010\u0015\u001a\u0005\b\u0081\u0001\u0010\u0016R\u001a\u0010\u0086\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010\u0006\u001a\u0005\b\u0083\u0001\u0010\bR \u0010\u0088\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010\f\u001a\u0005\b\u0085\u0001\u0010\rR \u0010\u008a\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010\f\u001a\u0005\b\u0087\u0001\u0010\rR \u0010\u008c\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010\f\u001a\u0005\b\u0089\u0001\u0010\rR\u001a\u0010\u008e\u0001\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010\u0015\u001a\u0005\b\u008b\u0001\u0010\u0016R\u001a\u0010\u0090\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010\u0006\u001a\u0005\b\u008d\u0001\u0010\bR \u0010\u0092\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010\f\u001a\u0005\b\u008f\u0001\u0010\rR \u0010\u0094\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010\f\u001a\u0005\b\u0091\u0001\u0010\rR \u0010\u0096\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010\f\u001a\u0005\b\u0093\u0001\u0010\rR\u001a\u0010\u0098\u0001\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010\u0015\u001a\u0005\b\u0095\u0001\u0010\u0016R\u001a\u0010\u009a\u0001\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010\u0006\u001a\u0005\b\u0097\u0001\u0010\bR \u0010\u009c\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010\f\u001a\u0005\b\u0099\u0001\u0010\rR \u0010\u009e\u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009d\u0001\u0010\f\u001a\u0005\b\u009b\u0001\u0010\rR \u0010 \u0001\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010\f\u001a\u0005\b\u009d\u0001\u0010\rR\u001a\u0010¢\u0001\u001a\u00020\u00138\u0006¢\u0006\u000e\n\u0005\b¡\u0001\u0010\u0015\u001a\u0005\b\u009f\u0001\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006£\u0001"}, m122960d2 = {"Ll0/u;", "", "<init>", "()V", "Lc2/h0;", "b", "Lc2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lc2/h0;", "BodyLargeFont", "Ll2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "BodyLargeLineHeight", "d", "BodyLargeSize", "e", "BodyLargeTracking", "Lc2/d0;", PhoneLaunchActivity.TAG, "Lc2/d0;", "()Lc2/d0;", "BodyLargeWeight", "g", "BodyMediumFont", "h", "BodyMediumLineHeight", "i", "BodyMediumSize", "j", "BodyMediumTracking", "k", "BodyMediumWeight", "l", "BodySmallFont", "m", "BodySmallLineHeight", "n", "BodySmallSize", "o", "BodySmallTracking", "p", "BodySmallWeight", "q", "DisplayLargeFont", "r", "DisplayLargeLineHeight", "s", "DisplayLargeSize", "t", "DisplayLargeTracking", "u", "DisplayLargeWeight", Defaults.ABLY_VERSION_PARAM, "DisplayMediumFont", "w", "DisplayMediumLineHeight", "x", "DisplayMediumSize", "y", "DisplayMediumTracking", "z", "DisplayMediumWeight", "A", "DisplaySmallFont", "B", "DisplaySmallLineHeight", "C", "DisplaySmallSize", "D", "DisplaySmallTracking", "E", "DisplaySmallWeight", "F", "HeadlineLargeFont", "G", "HeadlineLargeLineHeight", "H", "HeadlineLargeSize", "I", "HeadlineLargeTracking", "HeadlineLargeWeight", "K", "HeadlineMediumFont", "L", "HeadlineMediumLineHeight", "M", "HeadlineMediumSize", "N", "HeadlineMediumTracking", "O", "HeadlineMediumWeight", "P", "HeadlineSmallFont", "Q", "HeadlineSmallLineHeight", "R", "HeadlineSmallSize", "S", "HeadlineSmallTracking", "T", "HeadlineSmallWeight", "U", "LabelLargeFont", "V", "LabelLargeLineHeight", "W", "LabelLargeSize", "X", "LabelLargeTracking", "Y", "LabelLargeWeight", "Z", "LabelMediumFont", "a0", "LabelMediumLineHeight", "b0", "LabelMediumSize", "c0", "LabelMediumTracking", "d0", "LabelMediumWeight", "e0", "LabelSmallFont", "f0", "LabelSmallLineHeight", "g0", "LabelSmallSize", "h0", "LabelSmallTracking", "i0", "LabelSmallWeight", "j0", "TitleLargeFont", "k0", "TitleLargeLineHeight", "l0", "TitleLargeSize", "m0", "TitleLargeTracking", "n0", "TitleLargeWeight", "o0", "TitleMediumFont", "p0", "TitleMediumLineHeight", "q0", "TitleMediumSize", "r0", "TitleMediumTracking", "s0", "TitleMediumWeight", "t0", "TitleSmallFont", "u0", "TitleSmallLineHeight", "v0", "TitleSmallSize", "w0", "TitleSmallTracking", "x0", "TitleSmallWeight", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.u */
/* loaded from: classes.dex */
public final class C42560u {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 DisplaySmallFont;

    /* renamed from: B, reason: from kotlin metadata */
    public static final long DisplaySmallLineHeight;

    /* renamed from: C, reason: from kotlin metadata */
    public static final long DisplaySmallSize;

    /* renamed from: D, reason: from kotlin metadata */
    public static final long DisplaySmallTracking;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight DisplaySmallWeight;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 HeadlineLargeFont;

    /* renamed from: G, reason: from kotlin metadata */
    public static final long HeadlineLargeLineHeight;

    /* renamed from: H, reason: from kotlin metadata */
    public static final long HeadlineLargeSize;

    /* renamed from: I, reason: from kotlin metadata */
    public static final long HeadlineLargeTracking;

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight HeadlineLargeWeight;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 HeadlineMediumFont;

    /* renamed from: L, reason: from kotlin metadata */
    public static final long HeadlineMediumLineHeight;

    /* renamed from: M, reason: from kotlin metadata */
    public static final long HeadlineMediumSize;

    /* renamed from: N, reason: from kotlin metadata */
    public static final long HeadlineMediumTracking;

    /* renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight HeadlineMediumWeight;

    /* renamed from: P, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 HeadlineSmallFont;

    /* renamed from: Q, reason: from kotlin metadata */
    public static final long HeadlineSmallLineHeight;

    /* renamed from: R, reason: from kotlin metadata */
    public static final long HeadlineSmallSize;

    /* renamed from: S, reason: from kotlin metadata */
    public static final long HeadlineSmallTracking;

    /* renamed from: T, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight HeadlineSmallWeight;

    /* renamed from: U, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 LabelLargeFont;

    /* renamed from: V, reason: from kotlin metadata */
    public static final long LabelLargeLineHeight;

    /* renamed from: W, reason: from kotlin metadata */
    public static final long LabelLargeSize;

    /* renamed from: X, reason: from kotlin metadata */
    public static final long LabelLargeTracking;

    /* renamed from: Y, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight LabelLargeWeight;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 LabelMediumFont;

    /* renamed from: a */
    @NotNull
    public static final C42560u f169607a = new C42560u();

    /* renamed from: a0, reason: from kotlin metadata */
    public static final long LabelMediumLineHeight;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 BodyLargeFont;

    /* renamed from: b0, reason: from kotlin metadata */
    public static final long LabelMediumSize;

    /* renamed from: c, reason: from kotlin metadata */
    public static final long BodyLargeLineHeight;

    /* renamed from: c0, reason: from kotlin metadata */
    public static final long LabelMediumTracking;

    /* renamed from: d, reason: from kotlin metadata */
    public static final long BodyLargeSize;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight LabelMediumWeight;

    /* renamed from: e, reason: from kotlin metadata */
    public static final long BodyLargeTracking;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 LabelSmallFont;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight BodyLargeWeight;

    /* renamed from: f0, reason: from kotlin metadata */
    public static final long LabelSmallLineHeight;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 BodyMediumFont;

    /* renamed from: g0, reason: from kotlin metadata */
    public static final long LabelSmallSize;

    /* renamed from: h, reason: from kotlin metadata */
    public static final long BodyMediumLineHeight;

    /* renamed from: h0, reason: from kotlin metadata */
    public static final long LabelSmallTracking;

    /* renamed from: i, reason: from kotlin metadata */
    public static final long BodyMediumSize;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight LabelSmallWeight;

    /* renamed from: j, reason: from kotlin metadata */
    public static final long BodyMediumTracking;

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 TitleLargeFont;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight BodyMediumWeight;

    /* renamed from: k0, reason: from kotlin metadata */
    public static final long TitleLargeLineHeight;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 BodySmallFont;

    /* renamed from: l0, reason: from kotlin metadata */
    public static final long TitleLargeSize;

    /* renamed from: m, reason: from kotlin metadata */
    public static final long BodySmallLineHeight;

    /* renamed from: m0, reason: from kotlin metadata */
    public static final long TitleLargeTracking;

    /* renamed from: n, reason: from kotlin metadata */
    public static final long BodySmallSize;

    /* renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight TitleLargeWeight;

    /* renamed from: o, reason: from kotlin metadata */
    public static final long BodySmallTracking;

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 TitleMediumFont;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight BodySmallWeight;

    /* renamed from: p0, reason: from kotlin metadata */
    public static final long TitleMediumLineHeight;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 DisplayLargeFont;

    /* renamed from: q0, reason: from kotlin metadata */
    public static final long TitleMediumSize;

    /* renamed from: r, reason: from kotlin metadata */
    public static final long DisplayLargeLineHeight;

    /* renamed from: r0, reason: from kotlin metadata */
    public static final long TitleMediumTracking;

    /* renamed from: s, reason: from kotlin metadata */
    public static final long DisplayLargeSize;

    /* renamed from: s0, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight TitleMediumWeight;

    /* renamed from: t, reason: from kotlin metadata */
    public static final long DisplayLargeTracking;

    /* renamed from: t0, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 TitleSmallFont;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight DisplayLargeWeight;

    /* renamed from: u0, reason: from kotlin metadata */
    public static final long TitleSmallLineHeight;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final C7391h0 DisplayMediumFont;

    /* renamed from: v0, reason: from kotlin metadata */
    public static final long TitleSmallSize;

    /* renamed from: w, reason: from kotlin metadata */
    public static final long DisplayMediumLineHeight;

    /* renamed from: w0, reason: from kotlin metadata */
    public static final long TitleSmallTracking;

    /* renamed from: x, reason: from kotlin metadata */
    public static final long DisplayMediumSize;

    /* renamed from: x0, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight TitleSmallWeight;

    /* renamed from: y, reason: from kotlin metadata */
    public static final long DisplayMediumTracking;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final FontWeight DisplayMediumWeight;

    static {
        C42561v c42561v = C42561v.f169657a;
        BodyLargeFont = c42561v.m134129b();
        BodyLargeLineHeight = C42774w.m134874d(24.0d);
        BodyLargeSize = C42774w.m134876f(16);
        BodyLargeTracking = C42774w.m134874d(0.5d);
        BodyLargeWeight = c42561v.m134131d();
        BodyMediumFont = c42561v.m134129b();
        BodyMediumLineHeight = C42774w.m134874d(20.0d);
        BodyMediumSize = C42774w.m134876f(14);
        BodyMediumTracking = C42774w.m134874d(0.2d);
        BodyMediumWeight = c42561v.m134131d();
        BodySmallFont = c42561v.m134129b();
        BodySmallLineHeight = C42774w.m134874d(16.0d);
        BodySmallSize = C42774w.m134876f(12);
        BodySmallTracking = C42774w.m134874d(0.4d);
        BodySmallWeight = c42561v.m134131d();
        DisplayLargeFont = c42561v.m134128a();
        DisplayLargeLineHeight = C42774w.m134874d(64.0d);
        DisplayLargeSize = C42774w.m134876f(57);
        long jM134874d = C42774w.m134874d(0.2d);
        C42774w.m134872b(jM134874d);
        DisplayLargeTracking = C42774w.m134879i(C42773v.m134864f(jM134874d), -C42773v.m134866h(jM134874d));
        DisplayLargeWeight = c42561v.m134131d();
        DisplayMediumFont = c42561v.m134128a();
        DisplayMediumLineHeight = C42774w.m134874d(52.0d);
        DisplayMediumSize = C42774w.m134876f(45);
        DisplayMediumTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        DisplayMediumWeight = c42561v.m134131d();
        DisplaySmallFont = c42561v.m134128a();
        DisplaySmallLineHeight = C42774w.m134874d(44.0d);
        DisplaySmallSize = C42774w.m134876f(36);
        DisplaySmallTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        DisplaySmallWeight = c42561v.m134131d();
        HeadlineLargeFont = c42561v.m134128a();
        HeadlineLargeLineHeight = C42774w.m134874d(40.0d);
        HeadlineLargeSize = C42774w.m134876f(32);
        HeadlineLargeTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        HeadlineLargeWeight = c42561v.m134131d();
        HeadlineMediumFont = c42561v.m134128a();
        HeadlineMediumLineHeight = C42774w.m134874d(36.0d);
        HeadlineMediumSize = C42774w.m134876f(28);
        HeadlineMediumTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        HeadlineMediumWeight = c42561v.m134131d();
        HeadlineSmallFont = c42561v.m134128a();
        HeadlineSmallLineHeight = C42774w.m134874d(32.0d);
        HeadlineSmallSize = C42774w.m134876f(24);
        HeadlineSmallTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        HeadlineSmallWeight = c42561v.m134131d();
        LabelLargeFont = c42561v.m134129b();
        LabelLargeLineHeight = C42774w.m134874d(20.0d);
        LabelLargeSize = C42774w.m134876f(14);
        LabelLargeTracking = C42774w.m134874d(0.1d);
        LabelLargeWeight = c42561v.m134130c();
        LabelMediumFont = c42561v.m134129b();
        LabelMediumLineHeight = C42774w.m134874d(16.0d);
        LabelMediumSize = C42774w.m134876f(12);
        LabelMediumTracking = C42774w.m134874d(0.5d);
        LabelMediumWeight = c42561v.m134130c();
        LabelSmallFont = c42561v.m134129b();
        LabelSmallLineHeight = C42774w.m134874d(16.0d);
        LabelSmallSize = C42774w.m134876f(11);
        LabelSmallTracking = C42774w.m134874d(0.5d);
        LabelSmallWeight = c42561v.m134130c();
        TitleLargeFont = c42561v.m134128a();
        TitleLargeLineHeight = C42774w.m134874d(28.0d);
        TitleLargeSize = C42774w.m134876f(22);
        TitleLargeTracking = C42774w.m134874d(MapConstants.DEFAULT_COORDINATE);
        TitleLargeWeight = c42561v.m134131d();
        TitleMediumFont = c42561v.m134129b();
        TitleMediumLineHeight = C42774w.m134874d(24.0d);
        TitleMediumSize = C42774w.m134876f(16);
        TitleMediumTracking = C42774w.m134874d(0.2d);
        TitleMediumWeight = c42561v.m134130c();
        TitleSmallFont = c42561v.m134129b();
        TitleSmallLineHeight = C42774w.m134874d(20.0d);
        TitleSmallSize = C42774w.m134876f(14);
        TitleSmallTracking = C42774w.m134874d(0.1d);
        TitleSmallWeight = c42561v.m134130c();
    }

    /* renamed from: A */
    public final long m134053A() {
        return DisplaySmallLineHeight;
    }

    /* renamed from: B */
    public final long m134054B() {
        return DisplaySmallSize;
    }

    /* renamed from: C */
    public final long m134055C() {
        return DisplaySmallTracking;
    }

    @NotNull
    /* renamed from: D */
    public final FontWeight m134056D() {
        return DisplaySmallWeight;
    }

    @NotNull
    /* renamed from: E */
    public final C7391h0 m134057E() {
        return HeadlineLargeFont;
    }

    /* renamed from: F */
    public final long m134058F() {
        return HeadlineLargeLineHeight;
    }

    /* renamed from: G */
    public final long m134059G() {
        return HeadlineLargeSize;
    }

    /* renamed from: H */
    public final long m134060H() {
        return HeadlineLargeTracking;
    }

    @NotNull
    /* renamed from: I */
    public final FontWeight m134061I() {
        return HeadlineLargeWeight;
    }

    @NotNull
    /* renamed from: J */
    public final C7391h0 m134062J() {
        return HeadlineMediumFont;
    }

    /* renamed from: K */
    public final long m134063K() {
        return HeadlineMediumLineHeight;
    }

    /* renamed from: L */
    public final long m134064L() {
        return HeadlineMediumSize;
    }

    /* renamed from: M */
    public final long m134065M() {
        return HeadlineMediumTracking;
    }

    @NotNull
    /* renamed from: N */
    public final FontWeight m134066N() {
        return HeadlineMediumWeight;
    }

    @NotNull
    /* renamed from: O */
    public final C7391h0 m134067O() {
        return HeadlineSmallFont;
    }

    /* renamed from: P */
    public final long m134068P() {
        return HeadlineSmallLineHeight;
    }

    /* renamed from: Q */
    public final long m134069Q() {
        return HeadlineSmallSize;
    }

    /* renamed from: R */
    public final long m134070R() {
        return HeadlineSmallTracking;
    }

    @NotNull
    /* renamed from: S */
    public final FontWeight m134071S() {
        return HeadlineSmallWeight;
    }

    @NotNull
    /* renamed from: T */
    public final C7391h0 m134072T() {
        return LabelLargeFont;
    }

    /* renamed from: U */
    public final long m134073U() {
        return LabelLargeLineHeight;
    }

    /* renamed from: V */
    public final long m134074V() {
        return LabelLargeSize;
    }

    /* renamed from: W */
    public final long m134075W() {
        return LabelLargeTracking;
    }

    @NotNull
    /* renamed from: X */
    public final FontWeight m134076X() {
        return LabelLargeWeight;
    }

    @NotNull
    /* renamed from: Y */
    public final C7391h0 m134077Y() {
        return LabelMediumFont;
    }

    /* renamed from: Z */
    public final long m134078Z() {
        return LabelMediumLineHeight;
    }

    @NotNull
    /* renamed from: a */
    public final C7391h0 m134079a() {
        return BodyLargeFont;
    }

    /* renamed from: a0 */
    public final long m134080a0() {
        return LabelMediumSize;
    }

    /* renamed from: b */
    public final long m134081b() {
        return BodyLargeLineHeight;
    }

    /* renamed from: b0 */
    public final long m134082b0() {
        return LabelMediumTracking;
    }

    /* renamed from: c */
    public final long m134083c() {
        return BodyLargeSize;
    }

    @NotNull
    /* renamed from: c0 */
    public final FontWeight m134084c0() {
        return LabelMediumWeight;
    }

    /* renamed from: d */
    public final long m134085d() {
        return BodyLargeTracking;
    }

    @NotNull
    /* renamed from: d0 */
    public final C7391h0 m134086d0() {
        return LabelSmallFont;
    }

    @NotNull
    /* renamed from: e */
    public final FontWeight m134087e() {
        return BodyLargeWeight;
    }

    /* renamed from: e0 */
    public final long m134088e0() {
        return LabelSmallLineHeight;
    }

    @NotNull
    /* renamed from: f */
    public final C7391h0 m134089f() {
        return BodyMediumFont;
    }

    /* renamed from: f0 */
    public final long m134090f0() {
        return LabelSmallSize;
    }

    /* renamed from: g */
    public final long m134091g() {
        return BodyMediumLineHeight;
    }

    /* renamed from: g0 */
    public final long m134092g0() {
        return LabelSmallTracking;
    }

    /* renamed from: h */
    public final long m134093h() {
        return BodyMediumSize;
    }

    @NotNull
    /* renamed from: h0 */
    public final FontWeight m134094h0() {
        return LabelSmallWeight;
    }

    /* renamed from: i */
    public final long m134095i() {
        return BodyMediumTracking;
    }

    @NotNull
    /* renamed from: i0 */
    public final C7391h0 m134096i0() {
        return TitleLargeFont;
    }

    @NotNull
    /* renamed from: j */
    public final FontWeight m134097j() {
        return BodyMediumWeight;
    }

    /* renamed from: j0 */
    public final long m134098j0() {
        return TitleLargeLineHeight;
    }

    @NotNull
    /* renamed from: k */
    public final C7391h0 m134099k() {
        return BodySmallFont;
    }

    /* renamed from: k0 */
    public final long m134100k0() {
        return TitleLargeSize;
    }

    /* renamed from: l */
    public final long m134101l() {
        return BodySmallLineHeight;
    }

    /* renamed from: l0 */
    public final long m134102l0() {
        return TitleLargeTracking;
    }

    /* renamed from: m */
    public final long m134103m() {
        return BodySmallSize;
    }

    @NotNull
    /* renamed from: m0 */
    public final FontWeight m134104m0() {
        return TitleLargeWeight;
    }

    /* renamed from: n */
    public final long m134105n() {
        return BodySmallTracking;
    }

    @NotNull
    /* renamed from: n0 */
    public final C7391h0 m134106n0() {
        return TitleMediumFont;
    }

    @NotNull
    /* renamed from: o */
    public final FontWeight m134107o() {
        return BodySmallWeight;
    }

    /* renamed from: o0 */
    public final long m134108o0() {
        return TitleMediumLineHeight;
    }

    @NotNull
    /* renamed from: p */
    public final C7391h0 m134109p() {
        return DisplayLargeFont;
    }

    /* renamed from: p0 */
    public final long m134110p0() {
        return TitleMediumSize;
    }

    /* renamed from: q */
    public final long m134111q() {
        return DisplayLargeLineHeight;
    }

    /* renamed from: q0 */
    public final long m134112q0() {
        return TitleMediumTracking;
    }

    /* renamed from: r */
    public final long m134113r() {
        return DisplayLargeSize;
    }

    @NotNull
    /* renamed from: r0 */
    public final FontWeight m134114r0() {
        return TitleMediumWeight;
    }

    /* renamed from: s */
    public final long m134115s() {
        return DisplayLargeTracking;
    }

    @NotNull
    /* renamed from: s0 */
    public final C7391h0 m134116s0() {
        return TitleSmallFont;
    }

    @NotNull
    /* renamed from: t */
    public final FontWeight m134117t() {
        return DisplayLargeWeight;
    }

    /* renamed from: t0 */
    public final long m134118t0() {
        return TitleSmallLineHeight;
    }

    @NotNull
    /* renamed from: u */
    public final C7391h0 m134119u() {
        return DisplayMediumFont;
    }

    /* renamed from: u0 */
    public final long m134120u0() {
        return TitleSmallSize;
    }

    /* renamed from: v */
    public final long m134121v() {
        return DisplayMediumLineHeight;
    }

    /* renamed from: v0 */
    public final long m134122v0() {
        return TitleSmallTracking;
    }

    /* renamed from: w */
    public final long m134123w() {
        return DisplayMediumSize;
    }

    @NotNull
    /* renamed from: w0 */
    public final FontWeight m134124w0() {
        return TitleSmallWeight;
    }

    /* renamed from: x */
    public final long m134125x() {
        return DisplayMediumTracking;
    }

    @NotNull
    /* renamed from: y */
    public final FontWeight m134126y() {
        return DisplayMediumWeight;
    }

    @NotNull
    /* renamed from: z */
    public final C7391h0 m134127z() {
        return DisplaySmallFont;
    }
}

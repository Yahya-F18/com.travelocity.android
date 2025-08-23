package com.p063eg.android.p064ui.helpers;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.customview.widget.AbstractC3856a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.p063eg.android.p064ui.components.C8877R;
import io.ably.lib.transport.Defaults;
import java.util.List;
import jr3.C37921a;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* compiled from: EGDSSliderHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 -2\u00020\u0001:\b\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000fH\u0002¢\u0006\u0004\b,\u0010+J\u001f\u0010/\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0013H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\f2\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0013H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u0013H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0013¢\u0006\u0004\bB\u00103J\u0015\u0010C\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\bC\u00103J\u0015\u0010D\u001a\u00020\f2\u0006\u00109\u001a\u00020%¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010J¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020%2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\bN\u0010AJ\u0017\u0010O\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0014¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020F2\u0006\u0010\u0015\u001a\u00020\n¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\f2\u0006\u0010S\u001a\u00020%H\u0016¢\u0006\u0004\bT\u0010EJ\r\u0010U\u001a\u00020\u0013¢\u0006\u0004\bU\u0010#J\u0017\u0010W\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020\f2\u0006\u0010Y\u001a\u00020\u0013¢\u0006\u0004\bZ\u00103J\u0015\u0010[\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0013¢\u0006\u0004\b[\u00103J\u0015\u0010\\\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0013¢\u0006\u0004\b\\\u00103J\u001f\u0010_\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\u0013H\u0014¢\u0006\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010cR\u0016\u0010h\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010gR\u0016\u0010i\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010gR\u0016\u0010k\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010lR\u0016\u0010Y\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010jR\u0016\u0010n\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010jR\u0016\u0010o\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010jR\u0016\u0010p\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010jR\u0016\u0010q\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010jR\u001c\u0010t\u001a\b\u0018\u00010rR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010sR\u0016\u0010u\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010jR\u0016\u0010v\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010jR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR$\u0010K\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010MR\u0017\u0010\u0080\u0001\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010\u0083\u0001\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u008c\u0001"}, m122960d2 = {"Lcom/eg/android/ui/helpers/EGDSSliderHelper;", "Landroidx/appcompat/widget/AppCompatSeekBar;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/MotionEvent;", "event", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "pressed", "", "p", "(Landroid/view/MotionEvent;Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;)V", "", "touchX", "i", "(F)Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "", "factor", "thumb", "q", "(ILcom/eg/android/ui/helpers/EGDSSliderHelper$d;)V", "numberOfSteps", "o", "pressedThumb", "m", "(Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;)V", "Landroid/graphics/Rect;", "bounds", "setLeftThumbBound", "(Landroid/graphics/Rect;)V", "setRightThumbBound", "getMaxValue", "()I", "getMinValue", "", "isEnable", "Landroid/graphics/Bitmap;", "k", "(Z)Landroid/graphics/Bitmap;", "getThumbHalfWidth", "()F", "getThumbHalfHeight", "x", "step", "g", "(II)I", "activeColor", "setActiveColor", "(I)V", "Landroid/graphics/Canvas;", "canvas", "where", "h", "(Landroid/graphics/Canvas;F)V", "value", "l", "(FI)Z", "r", "(I)F", "n", "(F)I", "dispatchHoverEvent", "(Landroid/view/MotionEvent;)Z", "setLowerLimit", "setStep", "setIsSingleBar", "(Z)V", "", PillElement.JSON_PROPERTY_LABEL, "setSliderValueAccessibilityLabel", "(Ljava/lang/String;)V", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnRangeSeekBarChangeListener", "(Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;)V", "onTouchEvent", "onDraw", "(Landroid/graphics/Canvas;)V", "j", "(Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;)Ljava/lang/String;", "enabled", "setEnabled", "getUpperLimit", "Landroid/graphics/drawable/Drawable;", "setThumb", "(Landroid/graphics/drawable/Drawable;)V", "upperLimit", "setUpperLimit", "setMaxValue", "setMinValue", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "backgroundPaint", PhoneLaunchActivity.TAG, "linePaint", "F", "thumbHalfWidth", "thumbHalfHeight", "I", "barHeight", "Landroid/graphics/drawable/Drawable;", "thumbnail", "barMinValue", "barMaxValue", "lowerLimit", "multiple", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$b;", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$b;", "mTouchHelper", "maxValueThumbId", "minValueThumbId", "s", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "t", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;", "getListener", "()Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;", "setListener", "u", "Z", "isSingleBar", Defaults.ABLY_VERSION_PARAM, "Ljava/lang/String;", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Landroid/graphics/RectF;", "w", "Landroid/graphics/RectF;", "rectf", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class EGDSSliderHelper extends AppCompatSeekBar {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Paint backgroundPaint;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Paint linePaint;

    /* renamed from: g, reason: from kotlin metadata */
    public float thumbHalfWidth;

    /* renamed from: h, reason: from kotlin metadata */
    public float thumbHalfHeight;

    /* renamed from: i, reason: from kotlin metadata */
    public int barHeight;

    /* renamed from: j, reason: from kotlin metadata */
    public Drawable thumbnail;

    /* renamed from: k, reason: from kotlin metadata */
    public int upperLimit;

    /* renamed from: l, reason: from kotlin metadata */
    public int barMinValue;

    /* renamed from: m, reason: from kotlin metadata */
    public int barMaxValue;

    /* renamed from: n, reason: from kotlin metadata */
    public int lowerLimit;

    /* renamed from: o, reason: from kotlin metadata */
    public int multiple;

    /* renamed from: p, reason: from kotlin metadata */
    public C8900b mTouchHelper;

    /* renamed from: q, reason: from kotlin metadata */
    public int maxValueThumbId;

    /* renamed from: r, reason: from kotlin metadata */
    public int minValueThumbId;

    /* renamed from: s, reason: from kotlin metadata */
    public EnumC8902d pressedThumb;

    /* renamed from: t, reason: from kotlin metadata */
    public InterfaceC8901c listener;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isSingleBar;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public String accessibilityLabel;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final RectF rectf;

    /* compiled from: EGDSSliderHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/android/ui/helpers/EGDSSliderHelper$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "dp", "b", "(Landroid/content/Context;I)I", "DEFAULT_LINE_HEIGHT_IN_DP", "I", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.helpers.EGDSSliderHelper$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m35587b(Context context, int dp4) {
            return C38171b.m114355d(dp4 * (context.getResources().getDisplayMetrics().xdpi / 160));
        }

        public Companion() {
        }
    }

    /* compiled from: EGDSSliderHelper.kt */
    @Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\"\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010!\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J+\u0010%\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u0014\u0010/\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u0010.¨\u00062"}, m122960d2 = {"Lcom/eg/android/ui/helpers/EGDSSliderHelper$b;", "Landroidx/customview/widget/a;", "Landroid/view/View;", "forView", "<init>", "(Lcom/eg/android/ui/helpers/EGDSSliderHelper;Landroid/view/View;)V", "", "x", "y", "", "getVirtualViewAt", "(FF)I", "", "virtualViewIds", "", "getVisibleVirtualViews", "(Ljava/util/List;)V", "virtualViewId", "Landroid/view/accessibility/AccessibilityEvent;", "event", "onPopulateEventForVirtualView", "(ILandroid/view/accessibility/AccessibilityEvent;)V", "Ln3/j;", "node", "onPopulateNodeForVirtualView", "(ILn3/j;)V", "action", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "", "onPerformActionForVirtualView", "(IILandroid/os/Bundle;)Z", "host", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Ln3/j;)V", "args", "performAccessibilityAction", "(Landroid/view/View;ILandroid/os/Bundle;)Z", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "mTempRect", "b", "I", "MIN_VALUE_THUMB_ID", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "MAX_VALUE_THUMB_ID", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.helpers.EGDSSliderHelper$b */
    public final class C8900b extends AbstractC3856a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Rect mTempRect;

        /* renamed from: b, reason: from kotlin metadata */
        public final int MIN_VALUE_THUMB_ID;

        /* renamed from: c, reason: from kotlin metadata */
        public final int MAX_VALUE_THUMB_ID;

        /* renamed from: d */
        public final /* synthetic */ EGDSSliderHelper f44418d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8900b(@NotNull EGDSSliderHelper this$0, View forView) {
            super(forView);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(forView, "forView");
            this.f44418d = this$0;
            this.mTempRect = new Rect();
            this.MAX_VALUE_THUMB_ID = 1;
        }

        /* renamed from: a */
        public final EnumC8902d m35588a() {
            return getAccessibilityFocusedVirtualViewId() == this.MIN_VALUE_THUMB_ID ? EnumC8902d.MIN : EnumC8902d.MAX;
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public int getVirtualViewAt(float x14, float y14) {
            Rect rect = this.mTempRect;
            this.f44418d.setLeftThumbBound(rect);
            int i14 = (int) x14;
            int i15 = (int) y14;
            if (rect.contains(i14, i15)) {
                return this.MIN_VALUE_THUMB_ID;
            }
            this.f44418d.setRightThumbBound(rect);
            if (rect.contains(i14, i15)) {
                return this.MAX_VALUE_THUMB_ID;
            }
            return Integer.MIN_VALUE;
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void getVisibleVirtualViews(@NotNull List<Integer> virtualViewIds) {
            Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
            virtualViewIds.add(Integer.valueOf(this.MIN_VALUE_THUMB_ID));
            virtualViewIds.add(Integer.valueOf(this.MAX_VALUE_THUMB_ID));
        }

        @Override // androidx.customview.widget.AbstractC3856a, p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View host, @NotNull C53645j info) {
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.m168145I0(true);
            info.m168201o0(true);
            info.m168186g0(EGDSSliderHelper.class.getName());
            info.m168175b(C53645j.a.f214894r);
            info.m168175b(C53645j.a.f214893q);
            info.m168175b(C53645j.a.f214870L);
            if (!this.f44418d.isSingleBar) {
                info.m168175b(new C53645j.a(C8877R.id.slide_min_increase, C37921a.m113653e(this.f44418d.getContext().getString(C8877R.string.slider_accessibility_increase_min_TEMPLATE)).m113662l(PillElement.JSON_PROPERTY_LABEL, this.f44418d.accessibilityLabel).m113657b().toString()));
                info.m168175b(new C53645j.a(C8877R.id.slide_min_decrease, C37921a.m113653e(this.f44418d.getContext().getString(C8877R.string.slider_accessibility_decrease_min_TEMPLATE)).m113662l(PillElement.JSON_PROPERTY_LABEL, this.f44418d.accessibilityLabel).m113657b().toString()));
            }
            info.m168175b(new C53645j.a(C8877R.id.slide_max_increase, C37921a.m113653e(this.f44418d.getContext().getString(C8877R.string.slider_accessibility_increase_max_TEMPLATE)).m113662l(PillElement.JSON_PROPERTY_LABEL, this.f44418d.accessibilityLabel).m113657b().toString()));
            info.m168175b(new C53645j.a(C8877R.id.slide_max_decrease, C37921a.m113653e(this.f44418d.getContext().getString(C8877R.string.slider_accessibility_decrease_max_TEMPLATE)).m113662l(PillElement.JSON_PROPERTY_LABEL, this.f44418d.accessibilityLabel).m113657b().toString()));
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public boolean onPerformActionForVirtualView(int virtualViewId, int action, Bundle arguments) {
            return true;
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void onPopulateEventForVirtualView(int virtualViewId, @NotNull AccessibilityEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (!(virtualViewId == this.MIN_VALUE_THUMB_ID || virtualViewId == this.MAX_VALUE_THUMB_ID)) {
                throw new IllegalArgumentException("Invalid virtual view id");
            }
            event.getText().add(this.f44418d.m35577j(virtualViewId == this.MIN_VALUE_THUMB_ID ? EnumC8902d.MIN : EnumC8902d.MAX));
        }

        @Override // androidx.customview.widget.AbstractC3856a
        public void onPopulateNodeForVirtualView(int virtualViewId, @NotNull C53645j node) {
            Intrinsics.checkNotNullParameter(node, "node");
            int i14 = this.MIN_VALUE_THUMB_ID;
            if (!(virtualViewId == i14 || virtualViewId == this.MAX_VALUE_THUMB_ID)) {
                throw new IllegalArgumentException("Invalid virtual view id");
            }
            node.m168155N0(this.f44418d.m35577j(virtualViewId == i14 ? EnumC8902d.MIN : EnumC8902d.MAX));
            Rect rect = this.mTempRect;
            if (virtualViewId != this.MIN_VALUE_THUMB_ID || this.f44418d.isSingleBar) {
                this.f44418d.setRightThumbBound(rect);
            } else {
                this.f44418d.setLeftThumbBound(rect);
            }
            node.m168178c0(rect);
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(View host, int action, Bundle args) {
            if (action == 4096) {
                this.f44418d.m35584q(1, m35588a());
                return true;
            }
            if (action == 8192) {
                this.f44418d.m35584q(-1, m35588a());
                return true;
            }
            if (action == C8877R.id.slide_min_decrease) {
                this.f44418d.m35582o(-1, EnumC8902d.MIN);
                return true;
            }
            if (action == C8877R.id.slide_min_increase) {
                this.f44418d.m35582o(1, EnumC8902d.MIN);
                return true;
            }
            if (action == C8877R.id.slide_max_decrease) {
                this.f44418d.m35582o(-1, EnumC8902d.MAX);
                return true;
            }
            if (action != C8877R.id.slide_max_increase) {
                return super.performAccessibilityAction(host, action, args);
            }
            this.f44418d.m35582o(1, EnumC8902d.MAX);
            return true;
        }
    }

    /* compiled from: EGDSSliderHelper.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/eg/android/ui/helpers/EGDSSliderHelper$c;", "", "", "minValue", "maxValue", "Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "thumb", "", "b", "(IILcom/eg/android/ui/helpers/EGDSSliderHelper$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)V", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.helpers.EGDSSliderHelper$c */
    public interface InterfaceC8901c {
        /* renamed from: a */
        void mo35512a(int minValue, int maxValue);

        /* renamed from: b */
        void mo35513b(int minValue, int maxValue, EnumC8902d thumb);
    }

    /* compiled from: EGDSSliderHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/eg/android/ui/helpers/EGDSSliderHelper$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "uds-components_expediaRelease"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.helpers.EGDSSliderHelper$d */
    public enum EnumC8902d {
        MIN,
        MAX
    }

    /* compiled from: EGDSSliderHelper.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.eg.android.ui.helpers.EGDSSliderHelper$e */
    public /* synthetic */ class C8903e {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44422a;

        static {
            int[] iArr = new int[EnumC8902d.values().length];
            iArr[EnumC8902d.MIN.ordinal()] = 1;
            iArr[EnumC8902d.MAX.ordinal()] = 2;
            f44422a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSSliderHelper(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        this.linePaint = paint2;
        this.multiple = 1;
        this.maxValueThumbId = 1;
        this.accessibilityLabel = "";
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        this.barHeight = INSTANCE.m35587b(context, 2);
        int color = C0149a.getColor(context, C8877R.color.accent__2);
        int color2 = C0149a.getColor(context, C8877R.color.neutral__400);
        setThumb(new BitmapDrawable(getResources(), m35578k(true)));
        setActiveColor(color);
        paint.setColor(color2);
        setFocusable(false);
        setFocusableInTouchMode(false);
        this.mTouchHelper = new C8900b(this, this);
        setKeyProgressIncrement(1);
        C46023c1.m145021n0(this, this.mTouchHelper);
        this.rectf = new RectF();
    }

    /* renamed from: getMaxValue, reason: from getter */
    private final int getBarMaxValue() {
        return this.barMaxValue;
    }

    /* renamed from: getMinValue, reason: from getter */
    private final int getBarMinValue() {
        return this.barMinValue;
    }

    private final float getThumbHalfHeight() {
        return this.thumbHalfHeight;
    }

    private final float getThumbHalfWidth() {
        return this.thumbHalfWidth;
    }

    private final void setActiveColor(int activeColor) {
        this.linePaint.setColor(activeColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLeftThumbBound(Rect bounds) {
        int iM35585r = (int) (m35585r(this.barMinValue) - getThumbHalfWidth());
        bounds.left = iM35585r;
        float f14 = 2;
        bounds.right = iM35585r + ((int) (getThumbHalfWidth() * f14));
        bounds.top = 0;
        bounds.bottom = (int) (getThumbHalfHeight() * f14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRightThumbBound(Rect bounds) {
        int iM35585r = (int) (m35585r(this.barMaxValue) - getThumbHalfWidth());
        bounds.left = iM35585r;
        float f14 = 2;
        bounds.right = iM35585r + ((int) (getThumbHalfWidth() * f14));
        bounds.top = 0;
        bounds.bottom = (int) (getThumbHalfHeight() * f14);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        C8900b c8900b = this.mTouchHelper;
        if (c8900b != null) {
            Intrinsics.m123812g(c8900b);
            Intrinsics.m123812g(event);
            if (c8900b.dispatchHoverEvent(event)) {
                return true;
            }
        }
        return super.dispatchHoverEvent(event);
    }

    /* renamed from: g */
    public final int m35574g(int x14, int step) {
        double d14 = x14;
        double d15 = step;
        return Math.max(0, Math.min((int) (Math.rint(d14 / d15) * d15), this.upperLimit));
    }

    public final InterfaceC8901c getListener() {
        return this.listener;
    }

    public final int getUpperLimit() {
        return this.upperLimit;
    }

    /* renamed from: h */
    public final void m35575h(Canvas canvas, float where) {
        canvas.save();
        canvas.translate(where - this.thumbHalfWidth, 0.0f);
        Drawable drawable = this.thumbnail;
        Intrinsics.m123812g(drawable);
        drawable.draw(canvas);
        canvas.restore();
    }

    /* renamed from: i */
    public final EnumC8902d m35576i(float touchX) {
        boolean zM35579l = m35579l(touchX, this.barMinValue);
        boolean zM35579l2 = m35579l(touchX, this.barMaxValue);
        if (zM35579l && zM35579l2) {
            return touchX / ((float) getWidth()) > 0.5f ? EnumC8902d.MIN : EnumC8902d.MAX;
        }
        if (zM35579l) {
            return EnumC8902d.MIN;
        }
        if (zM35579l2) {
            return EnumC8902d.MAX;
        }
        return null;
    }

    @NotNull
    /* renamed from: j */
    public final String m35577j(@NotNull EnumC8902d thumb) {
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        return this.isSingleBar ? C37921a.m113653e(getContext().getString(C8877R.string.f44329xb8ec6ff1)).m113662l("name", this.accessibilityLabel).m113662l("value", String.valueOf(getBarMaxValue() + this.lowerLimit)).m113657b().toString() : thumb == EnumC8902d.MIN ? C37921a.m113653e(getContext().getString(C8877R.string.accessibility_slider_cont_desc_name_role_value_min_TEMPLATE)).m113662l("name", this.accessibilityLabel).m113662l("value", String.valueOf(this.lowerLimit + getBarMinValue())).m113657b().toString() : C37921a.m113653e(getContext().getString(C8877R.string.accessibility_slider_cont_desc_name_role_value_max_TEMPLATE)).m113662l("name", this.accessibilityLabel).m113662l("value", String.valueOf(getBarMaxValue() + this.lowerLimit)).m113657b().toString();
    }

    /* renamed from: k */
    public final Bitmap m35578k(boolean isEnable) throws Resources.NotFoundException {
        float dimension = getContext().getResources().getDimension(C8877R.dimen.slider__handle__default__sizing);
        float f14 = getContext().getResources().getDisplayMetrics().density;
        float f15 = 2;
        float f16 = dimension / f15;
        float f17 = f15 * f14;
        int i14 = (int) (dimension + (f17 * f15));
        float f18 = i14;
        int i15 = (int) (f17 + f18);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (isEnable) {
            paint.setColor(C0149a.getColor(getContext(), C8877R.color.accent__2));
        } else {
            paint.setColor(C0149a.getColor(getContext(), C8877R.color.neutral__500));
        }
        paint.setStyle(Paint.Style.FILL);
        Bitmap bitmap = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
        new Canvas(bitmap).drawCircle(f18 / 2.0f, (i15 - f14) / f15, f16, paint);
        Intrinsics.checkNotNullExpressionValue(bitmap, "bitmap");
        return bitmap;
    }

    /* renamed from: l */
    public final boolean m35579l(float touchX, int value) {
        return Math.abs(touchX - m35585r(value)) <= this.thumbHalfWidth;
    }

    /* renamed from: m */
    public final void m35580m(EnumC8902d pressedThumb) {
        C8900b c8900b = this.mTouchHelper;
        if (c8900b != null) {
            Intrinsics.m123812g(c8900b);
            c8900b.invalidateVirtualView(pressedThumb == EnumC8902d.MIN ? this.minValueThumbId : this.maxValueThumbId);
        }
    }

    /* renamed from: n */
    public final int m35581n(float x14) {
        float width = getWidth();
        float f14 = this.thumbHalfWidth;
        return C38171b.m114355d(((x14 - f14) / (width - (2 * f14))) * this.upperLimit);
    }

    /* renamed from: o */
    public final void m35582o(int numberOfSteps, EnumC8902d thumb) {
        int i14 = C8903e.f44422a[thumb.ordinal()];
        if (i14 == 1) {
            setMinValue(getBarMinValue() + (numberOfSteps * this.multiple));
        } else if (i14 == 2) {
            setMaxValue(getBarMaxValue() + (numberOfSteps * this.multiple));
        }
        InterfaceC8901c interfaceC8901c = this.listener;
        if (interfaceC8901c != null) {
            Intrinsics.m123812g(interfaceC8901c);
            interfaceC8901c.mo35513b(getBarMinValue(), getBarMaxValue(), thumb);
        }
        m35580m(this.pressedThumb);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.rectf.top = (getHeight() - this.barHeight) / 2.0f;
        this.rectf.bottom = (getHeight() + this.barHeight) / 2.0f;
        this.rectf.left = getThumbHalfWidth();
        this.rectf.right = getWidth() - getThumbHalfWidth();
        RectF rectF = this.rectf;
        int i14 = this.barHeight;
        canvas.drawRoundRect(rectF, i14 / 2.0f, i14 / 2.0f, this.backgroundPaint);
        this.rectf.left = m35585r(this.barMinValue);
        this.rectf.right = m35585r(this.barMaxValue);
        RectF rectF2 = this.rectf;
        int i15 = this.barHeight;
        canvas.drawRoundRect(rectF2, i15 / 2.0f, i15 / 2.0f, this.linePaint);
        if (!this.isSingleBar) {
            m35575h(canvas, this.rectf.left);
        }
        m35575h(canvas, this.rectf.right);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = this.thumbnail;
        Intrinsics.m123812g(drawable);
        int intrinsicWidth = drawable.getIntrinsicWidth() * 2;
        if (View.MeasureSpec.getMode(widthMeasureSpec) != 0) {
            intrinsicWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        }
        Drawable drawable2 = this.thumbnail;
        Intrinsics.m123812g(drawable2);
        int intrinsicHeight = drawable2.getIntrinsicHeight();
        if (View.MeasureSpec.getMode(heightMeasureSpec) != 0) {
            intrinsicHeight = Math.min(intrinsicHeight, View.MeasureSpec.getSize(heightMeasureSpec));
        }
        setMeasuredDimension(intrinsicWidth, intrinsicHeight);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return false;
        }
        if (this.pressedThumb == null) {
            EnumC8902d enumC8902dM35576i = m35576i(event.getX());
            this.pressedThumb = enumC8902dM35576i;
            if (enumC8902dM35576i == null) {
                return super.onTouchEvent(event);
            }
        }
        int action = event.getAction() & SuggestionResultType.REGION;
        if (action == 0) {
            EnumC8902d enumC8902d = this.pressedThumb;
            Intrinsics.m123812g(enumC8902d);
            m35583p(event, enumC8902d);
            invalidate();
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 1) {
            EnumC8902d enumC8902d2 = this.pressedThumb;
            Intrinsics.m123812g(enumC8902d2);
            m35583p(event, enumC8902d2);
            InterfaceC8901c interfaceC8901c = this.listener;
            if (interfaceC8901c != null) {
                interfaceC8901c.mo35513b(getBarMinValue(), getBarMaxValue(), this.pressedThumb);
            }
            m35580m(this.pressedThumb);
            this.pressedThumb = null;
            invalidate();
        } else if (action == 2) {
            EnumC8902d enumC8902d3 = this.pressedThumb;
            Intrinsics.m123812g(enumC8902d3);
            m35583p(event, enumC8902d3);
            invalidate();
            InterfaceC8901c interfaceC8901c2 = this.listener;
            if (interfaceC8901c2 != null) {
                interfaceC8901c2.mo35512a(getBarMinValue(), getBarMaxValue());
            }
        }
        return true;
    }

    /* renamed from: p */
    public final void m35583p(MotionEvent event, EnumC8902d pressed) {
        float x14 = event.getX();
        if (EnumC8902d.MIN == pressed) {
            if (x14 <= m35585r(getBarMaxValue() - this.multiple) && !this.isSingleBar) {
                setMinValue(m35581n(x14));
                return;
            }
            return;
        }
        if (EnumC8902d.MAX == pressed) {
            if (this.isSingleBar || x14 >= m35585r(getBarMinValue() + this.multiple)) {
                setMaxValue(m35581n(x14));
            }
        }
    }

    /* renamed from: q */
    public final void m35584q(int factor, EnumC8902d thumb) {
        int i14 = thumb == null ? -1 : C8903e.f44422a[thumb.ordinal()];
        if (i14 == 1) {
            setMinValue(getBarMinValue() + factor);
        } else if (i14 == 2) {
            setMaxValue(getBarMaxValue() + factor);
        }
        InterfaceC8901c interfaceC8901c = this.listener;
        if (interfaceC8901c != null) {
            Intrinsics.m123812g(interfaceC8901c);
            interfaceC8901c.mo35513b(getBarMinValue(), getBarMaxValue(), thumb);
        }
        m35580m(this.pressedThumb);
    }

    /* renamed from: r */
    public final float m35585r(int value) {
        float width = getWidth();
        float f14 = this.thumbHalfWidth;
        return f14 + ((value / this.upperLimit) * (width - (2 * f14)));
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        if (enabled) {
            setActiveColor(C0149a.getColor(getContext(), C8877R.color.accent__2));
            setThumb(new BitmapDrawable(getResources(), m35578k(true)));
        } else {
            setActiveColor(C0149a.getColor(getContext(), C8877R.color.neutral__500));
            setThumb(new BitmapDrawable(getResources(), m35578k(false)));
        }
    }

    public final void setIsSingleBar(boolean value) {
        this.isSingleBar = value;
    }

    public final void setListener(InterfaceC8901c interfaceC8901c) {
        this.listener = interfaceC8901c;
    }

    public final void setLowerLimit(int value) {
        this.lowerLimit = value;
    }

    public final void setMaxValue(int value) {
        this.barMaxValue = m35574g(value, this.multiple);
        setProgress(value);
        invalidate();
    }

    public final void setMinValue(int value) {
        int i14 = this.barMaxValue;
        if (value >= i14) {
            value = i14 - 1;
        } else if (value < 0) {
            value = 0;
        }
        this.barMinValue = m35574g(value, this.multiple);
        invalidate();
    }

    public final void setOnRangeSeekBarChangeListener(InterfaceC8901c listener) {
        this.listener = listener;
    }

    public final void setSliderValueAccessibilityLabel(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.accessibilityLabel = label;
    }

    public final void setStep(int step) {
        this.multiple = step;
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(@NotNull Drawable thumb) {
        Intrinsics.checkNotNullParameter(thumb, "thumb");
        this.thumbnail = thumb;
        this.thumbHalfWidth = thumb.getIntrinsicWidth() / 2.0f;
        this.thumbHalfHeight = thumb.getIntrinsicHeight() / 2.0f;
        thumb.setBounds(0, 0, thumb.getIntrinsicWidth(), thumb.getIntrinsicHeight());
    }

    public final void setUpperLimit(int upperLimit) {
        this.upperLimit = upperLimit;
        setMinValue(0);
        setMaxValue(upperLimit);
        setMax(upperLimit);
    }
}

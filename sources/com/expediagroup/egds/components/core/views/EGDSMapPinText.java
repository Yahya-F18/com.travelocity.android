package com.expediagroup.egds.components.core.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSMapPinText.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001SB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0016J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010 J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010'J\u0019\u0010)\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b)\u0010\u001eJ\u0019\u0010*\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b*\u0010\u001eJ\u000f\u0010+\u001a\u00020\u000fH\u0003¢\u0006\u0004\b+\u0010 R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u00104R,\u0010<\u001a\u001a\u0012\u0004\u0012\u000208\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020:09078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010JR\u0016\u0010L\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010FR\u0018\u0010O\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010NR\u0016\u0010R\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010Q¨\u0006T"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/views/EGDSMapPinText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", OTUXParamsKeys.OT_UX_WIDTH, "", "color", "Landroid/graphics/Paint$Join;", "join", "miter", "", "q", "(FILandroid/graphics/Paint$Join;F)V", "radius", "dx", "dy", "l", "(FFFI)V", "g", "Landroid/graphics/drawable/Drawable;", "getForeground", "()Landroid/graphics/drawable/Drawable;", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "n", "()V", "s", "requestLayout", "postInvalidate", "Landroid/content/res/TypedArray;", C20314k.a.f69536h, "r", "(Landroid/content/res/TypedArray;)V", "h", "m", "o", "p", "d", "I", "textLineHeight", "e", OTUXParamsKeys.OT_UX_BORDER_COLOR, "", "Lcom/expediagroup/egds/components/core/views/EGDSMapPinText$a$a;", PhoneLaunchActivity.TAG, "Ljava/util/List;", "outerShadows", "innerShadows", "", "", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "Ljava/util/Map;", "canvasStore", "i", "Landroid/graphics/Canvas;", "tempCanvas", "j", "Landroid/graphics/Bitmap;", "tempBitmap", "k", "Landroid/graphics/drawable/Drawable;", "foregroundDrawable", "F", "strokeWidth", "Ljava/lang/Integer;", "strokeColor", "Landroid/graphics/Paint$Join;", "strokeJoin", "strokeMiter", "", "[I", "lockedCompoundPadding", "", "Z", "frozen", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes7.dex */
public final class EGDSMapPinText extends AppCompatTextView {

    /* renamed from: s */
    public static final int f58805s = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public int textLineHeight;

    /* renamed from: e, reason: from kotlin metadata */
    public int borderColor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<Companion.a> outerShadows;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<Companion.a> innerShadows;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Pair<Canvas, Bitmap>> canvasStore;

    /* renamed from: i, reason: from kotlin metadata */
    public Canvas tempCanvas;

    /* renamed from: j, reason: from kotlin metadata */
    public Bitmap tempBitmap;

    /* renamed from: k, reason: from kotlin metadata */
    public Drawable foregroundDrawable;

    /* renamed from: l, reason: from kotlin metadata */
    public float strokeWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public Integer strokeColor;

    /* renamed from: n, reason: from kotlin metadata */
    public Paint.Join strokeJoin;

    /* renamed from: o, reason: from kotlin metadata */
    public float strokeMiter;

    /* renamed from: p, reason: from kotlin metadata */
    public int[] lockedCompoundPadding;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean frozen;

    /* compiled from: EGDSMapPinText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Lkotlin/Unit;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.views.EGDSMapPinText$b */
    public static final class C18487b extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f58825e;

        /* renamed from: f */
        public final /* synthetic */ Bitmap f58826f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18487b(String str, Bitmap bitmap) {
            super(0);
            this.f58825e = str;
            this.f58826f = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Unit invoke() {
            Canvas canvas = EGDSMapPinText.this.tempCanvas;
            if (canvas == null) {
                return null;
            }
            EGDSMapPinText eGDSMapPinText = EGDSMapPinText.this;
            eGDSMapPinText.canvasStore.put(this.f58825e, new Pair(canvas, this.f58826f));
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EGDSMapPinText(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.outerShadows = new ArrayList();
        this.innerShadows = new ArrayList();
        this.canvasStore = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18376R.styleable.EGDSMapPinText, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        m46654r(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: g */
    public final void m46646g(float radius, float dx4, float dy3, int color) {
        if (radius == 0.0f) {
            this.innerShadows.add(new Companion.a(1.0E-4f, dx4, dy3, color));
        } else {
            this.innerShadows.add(new Companion.a(radius, dx4, dy3, color));
        }
    }

    @Override // android.view.View
    public Drawable getForeground() {
        Drawable drawable = this.foregroundDrawable;
        return drawable == null ? drawable : new ColorDrawable(getCurrentTextColor());
    }

    /* renamed from: h */
    public final void m46647h(TypedArray attributes) {
        m46646g(attributes.getDimensionPixelSize(C18376R.styleable.EGDSMapPinText_innerShadowRadius, 0), attributes.getDimensionPixelOffset(C18376R.styleable.EGDSMapPinText_innerShadowDx, 0), attributes.getDimensionPixelOffset(C18376R.styleable.EGDSMapPinText_innerShadowDy, 0), attributes.getColor(C18376R.styleable.EGDSMapPinText_innerShadowColor, 0));
    }

    /* renamed from: l */
    public final void m46648l(float radius, float dx4, float dy3, int color) {
        if (radius == 0.0f) {
            this.outerShadows.add(new Companion.a(1.0E-4f, dx4, dy3, color));
        } else {
            this.outerShadows.add(new Companion.a(radius, dx4, dy3, color));
        }
    }

    /* renamed from: m */
    public final void m46649m(Canvas canvas) {
        Bitmap bitmap = this.tempBitmap;
        if (bitmap != null && canvas != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Canvas canvas2 = this.tempCanvas;
        if (canvas2 != null) {
            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    /* renamed from: n */
    public final void m46650n() {
        this.lockedCompoundPadding = new int[]{getCompoundPaddingLeft(), getCompoundPaddingRight(), getCompoundPaddingTop(), getCompoundPaddingBottom()};
        this.frozen = true;
    }

    /* renamed from: o */
    public final void m46651o(Canvas canvas) {
        Drawable drawable;
        BitmapDrawable bitmapDrawable = (BitmapDrawable) this.foregroundDrawable;
        Paint paint = bitmapDrawable != null ? bitmapDrawable.getPaint() : null;
        if (paint != null) {
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        }
        Drawable drawable2 = this.foregroundDrawable;
        if (drawable2 != null) {
            Rect clipBounds = canvas != null ? canvas.getClipBounds() : null;
            Intrinsics.m123812g(clipBounds);
            drawable2.setBounds(clipBounds);
        }
        Canvas canvas2 = this.tempCanvas;
        if (canvas2 != null && (drawable = this.foregroundDrawable) != null) {
            drawable.draw(canvas2);
        }
        Bitmap bitmap = this.tempBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        Canvas canvas3 = this.tempCanvas;
        if (canvas3 != null) {
            canvas3.drawColor(0, PorterDuff.Mode.CLEAR);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        m46650n();
        Drawable background = getBackground();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        int currentTextColor = getCurrentTextColor();
        setCompoundDrawables(null, null, null, null);
        for (Companion.a aVar : this.outerShadows) {
            setShadowLayer(aVar.getRadius(), aVar.getDx(), aVar.getDy(), aVar.getColor());
            super.onDraw(canvas);
        }
        setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        setTextColor(currentTextColor);
        Drawable drawable = this.foregroundDrawable;
        if (drawable != null && (drawable instanceof BitmapDrawable)) {
            m46652p();
            Canvas canvas2 = this.tempCanvas;
            if (canvas2 != null) {
                super.onDraw(canvas2);
            }
            m46651o(canvas);
        }
        if (this.strokeColor != null) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeJoin(this.strokeJoin);
            paint.setStrokeMiter(this.strokeMiter);
            Integer num = this.strokeColor;
            Intrinsics.m123812g(num);
            setTextColor(num.intValue());
            paint.setStrokeWidth(this.strokeWidth);
            super.onDraw(canvas);
            paint.setStyle(Paint.Style.FILL);
            setTextColor(currentTextColor);
        }
        if (this.innerShadows.size() > 0) {
            m46652p();
            TextPaint paint2 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
            for (Companion.a aVar2 : this.innerShadows) {
                setTextColor(aVar2.getColor());
                Canvas canvas3 = this.tempCanvas;
                if (canvas3 != null) {
                    super.onDraw(canvas3);
                }
                setTextColor(0);
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                paint2.setMaskFilter(new BlurMaskFilter(aVar2.getRadius(), BlurMaskFilter.Blur.NORMAL));
                Canvas canvas4 = this.tempCanvas;
                if (canvas4 != null) {
                    canvas4.save();
                }
                Canvas canvas5 = this.tempCanvas;
                if (canvas5 != null) {
                    canvas5.translate(aVar2.getDx(), aVar2.getDy());
                }
                Canvas canvas6 = this.tempCanvas;
                if (canvas6 != null) {
                    super.onDraw(canvas6);
                }
                Canvas canvas7 = this.tempCanvas;
                if (canvas7 != null) {
                    canvas7.restore();
                }
                m46649m(canvas);
                paint2.setXfermode(null);
                paint2.setMaskFilter(null);
                setTextColor(currentTextColor);
                setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }
        setCompoundDrawablesWithIntrinsicBounds(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        setBackgroundDrawable(background);
        setTextColor(currentTextColor);
        m46655s();
    }

    @SuppressLint({"DefaultLocale"})
    /* renamed from: p */
    public final void m46652p() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f160334a;
        String str = String.format("%dx%d", Arrays.copyOf(new Object[]{Integer.valueOf(getWidth()), Integer.valueOf(getHeight()), Locale.ROOT}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Pair<Canvas, Bitmap> pair = this.canvasStore.get(str);
        if (pair != null) {
            this.tempCanvas = pair.m122970e();
            this.tempBitmap = pair.m122971f();
            return;
        }
        this.tempCanvas = new Canvas();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.tempBitmap = bitmapCreateBitmap;
        Canvas canvas = this.tempCanvas;
        if (canvas != null) {
            canvas.setBitmap(bitmapCreateBitmap);
        }
        Bitmap bitmap = this.tempBitmap;
        if (bitmap != null) {
            new C18487b(str, bitmap);
        }
    }

    @Override // android.view.View
    public void postInvalidate() {
        if (this.frozen) {
            return;
        }
        super.postInvalidate();
    }

    /* renamed from: q */
    public final void m46653q(float width, int color, @NotNull Paint.Join join, float miter) {
        Intrinsics.checkNotNullParameter(join, "join");
        this.strokeWidth = width;
        this.strokeColor = Integer.valueOf(color);
        this.strokeJoin = join;
        this.strokeMiter = miter;
    }

    @SuppressLint({"LongMethod"})
    /* renamed from: r */
    public final void m46654r(TypedArray attributes) {
        this.borderColor = attributes.getColor(C18376R.styleable.EGDSMapPinText_borderColor, getContext().getColor(C18376R.color.map__pin__label__border_color));
        this.textLineHeight = attributes.getDimensionPixelSize(C18376R.styleable.EGDSMapPinText_textLineHeight, 0);
        if (attributes.hasValue(C18376R.styleable.EGDSMapPinText_backgrounds)) {
            Drawable drawable = attributes.getDrawable(C18376R.styleable.EGDSMapPinText_backgrounds);
            if (drawable != null) {
                setBackgroundDrawable(drawable);
            } else {
                setBackgroundColor(attributes.getColor(C18376R.styleable.EGDSMapPinText_backgrounds, DefaultPolylineConfiguration.color));
            }
        }
        if (attributes.hasValue(C18376R.styleable.EGDSMapPinText_innerShadowColor)) {
            m46647h(attributes);
        }
        if (attributes.hasValue(C18376R.styleable.EGDSMapPinText_outerShadowColor)) {
            m46648l(attributes.getDimensionPixelSize(C18376R.styleable.EGDSMapPinText_outerShadowRadius, 0), attributes.getDimensionPixelOffset(C18376R.styleable.EGDSMapPinText_outerShadowDx, 0), attributes.getDimensionPixelOffset(C18376R.styleable.EGDSMapPinText_outerShadowDy, 0), attributes.getColor(C18376R.styleable.EGDSMapPinText_outerShadowColor, 0));
        }
        if (attributes.hasValue(C18376R.styleable.EGDSMapPinText_strokeColor)) {
            float dimensionPixelSize = attributes.getDimensionPixelSize(C18376R.styleable.EGDSMapPinText_strokeWidth, 1);
            int color = attributes.getColor(C18376R.styleable.EGDSMapPinText_strokeColor, 0);
            float dimensionPixelSize2 = attributes.getDimensionPixelSize(C18376R.styleable.EGDSMapPinText_strokeMiter, 10);
            int i14 = attributes.getInt(C18376R.styleable.EGDSMapPinText_strokeJoinStyle, 0);
            Paint.Join join = i14 != 0 ? i14 != 1 ? i14 != 2 ? null : Paint.Join.ROUND : Paint.Join.BEVEL : Paint.Join.MITER;
            if (join != null) {
                m46653q(dimensionPixelSize, color, join, dimensionPixelSize2);
            }
        }
    }

    @Override // android.view.View
    public void requestLayout() {
        if (this.frozen) {
            return;
        }
        super.requestLayout();
    }

    /* renamed from: s */
    public final void m46655s() {
        this.frozen = false;
    }
}

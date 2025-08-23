package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p034b3.C5939h;
import p034b3.C5942k;
import p167d3.C21209a;
import p203e8.AbstractC24302b;
import p203e8.C24301a;
import p203e8.C24304d;

/* loaded from: classes12.dex */
public class AnimatedVectorDrawableCompat extends VectorDrawableCommon implements Animatable {

    /* renamed from: e */
    public C4816c f26547e;

    /* renamed from: f */
    public Context f26548f;

    /* renamed from: g */
    public ArgbEvaluator f26549g;

    /* renamed from: h */
    public C4817d f26550h;

    /* renamed from: i */
    public Animator.AnimatorListener f26551i;

    /* renamed from: j */
    public ArrayList<AbstractC24302b> f26552j;

    /* renamed from: k */
    public final Drawable.Callback f26553k;

    /* renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$a */
    public class C4814a implements Drawable.Callback {
        public C4814a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            AnimatedVectorDrawableCompat.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j14) {
            AnimatedVectorDrawableCompat.this.scheduleSelf(runnable, j14);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            AnimatedVectorDrawableCompat.this.unscheduleSelf(runnable);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$b */
    public class C4815b extends AnimatorListenerAdapter {
        public C4815b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f26552j);
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                ((AbstractC24302b) arrayList.get(i14)).mo50424b(AnimatedVectorDrawableCompat.this);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ArrayList arrayList = new ArrayList(AnimatedVectorDrawableCompat.this.f26552j);
            int size = arrayList.size();
            for (int i14 = 0; i14 < size; i14++) {
                ((AbstractC24302b) arrayList.get(i14)).mo50425c(AnimatedVectorDrawableCompat.this);
            }
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$c */
    public static class C4816c extends Drawable.ConstantState {

        /* renamed from: a */
        public int f26556a;

        /* renamed from: b */
        public VectorDrawableCompat f26557b;

        /* renamed from: c */
        public AnimatorSet f26558c;

        /* renamed from: d */
        public ArrayList<Animator> f26559d;

        /* renamed from: e */
        public C1737a<Animator, String> f26560e;

        public C4816c(Context context, C4816c c4816c, Drawable.Callback callback, Resources resources) {
            if (c4816c != null) {
                this.f26556a = c4816c.f26556a;
                VectorDrawableCompat vectorDrawableCompat = c4816c.f26557b;
                if (vectorDrawableCompat != null) {
                    Drawable.ConstantState constantState = vectorDrawableCompat.getConstantState();
                    if (resources != null) {
                        this.f26557b = (VectorDrawableCompat) constantState.newDrawable(resources);
                    } else {
                        this.f26557b = (VectorDrawableCompat) constantState.newDrawable();
                    }
                    VectorDrawableCompat vectorDrawableCompat2 = (VectorDrawableCompat) this.f26557b.mutate();
                    this.f26557b = vectorDrawableCompat2;
                    vectorDrawableCompat2.setCallback(callback);
                    this.f26557b.setBounds(c4816c.f26557b.getBounds());
                    this.f26557b.m23079g(false);
                }
                ArrayList<Animator> arrayList = c4816c.f26559d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f26559d = new ArrayList<>(size);
                    this.f26560e = new C1737a<>(size);
                    for (int i14 = 0; i14 < size; i14++) {
                        Animator animator = c4816c.f26559d.get(i14);
                        Animator animatorClone = animator.clone();
                        String str = c4816c.f26560e.get(animator);
                        animatorClone.setTarget(this.f26557b.m23076c(str));
                        this.f26559d.add(animatorClone);
                        this.f26560e.put(animatorClone, str);
                    }
                    m23072a();
                }
            }
        }

        /* renamed from: a */
        public void m23072a() {
            if (this.f26558c == null) {
                this.f26558c = new AnimatorSet();
            }
            this.f26558c.playTogether(this.f26559d);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26556a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public AnimatedVectorDrawableCompat() {
        this(null, null, null);
    }

    /* renamed from: a */
    public static AnimatedVectorDrawableCompat m23065a(@NonNull Context context, int i14) throws Resources.NotFoundException {
        AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat(context);
        Drawable drawableM26623e = C5939h.m26623e(context.getResources(), i14, context.getTheme());
        animatedVectorDrawableCompat.f26562d = drawableM26623e;
        drawableM26623e.setCallback(animatedVectorDrawableCompat.f26553k);
        animatedVectorDrawableCompat.f26550h = new C4817d(animatedVectorDrawableCompat.f26562d.getConstantState());
        return animatedVectorDrawableCompat;
    }

    /* renamed from: c */
    public static void m23066c(@NonNull AnimatedVectorDrawable animatedVectorDrawable, @NonNull AbstractC24302b abstractC24302b) {
        animatedVectorDrawable.registerAnimationCallback(abstractC24302b.m71719a());
    }

    /* renamed from: g */
    public static boolean m23067g(AnimatedVectorDrawable animatedVectorDrawable, AbstractC24302b abstractC24302b) {
        return animatedVectorDrawable.unregisterAnimationCallback(abstractC24302b.m71719a());
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62318a(drawable, theme);
        }
    }

    /* renamed from: b */
    public void m23068b(@NonNull AbstractC24302b abstractC24302b) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            m23066c((AnimatedVectorDrawable) drawable, abstractC24302b);
            return;
        }
        if (abstractC24302b == null) {
            return;
        }
        if (this.f26552j == null) {
            this.f26552j = new ArrayList<>();
        }
        if (this.f26552j.contains(abstractC24302b)) {
            return;
        }
        this.f26552j.add(abstractC24302b);
        if (this.f26551i == null) {
            this.f26551i = new C4815b();
        }
        this.f26547e.f26558c.addListener(this.f26551i);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return C21209a.m62319b(drawable);
        }
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* renamed from: d */
    public final void m23069d() {
        Animator.AnimatorListener animatorListener = this.f26551i;
        if (animatorListener != null) {
            this.f26547e.f26558c.removeListener(animatorListener);
            this.f26551i = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.f26547e.f26557b.draw(canvas);
        if (this.f26547e.f26558c.isStarted()) {
            invalidateSelf();
        }
    }

    /* renamed from: e */
    public final void m23070e(String str, Animator animator) {
        animator.setTarget(this.f26547e.f26557b.m23076c(str));
        C4816c c4816c = this.f26547e;
        if (c4816c.f26559d == null) {
            c4816c.f26559d = new ArrayList<>();
            this.f26547e.f26560e = new C1737a<>();
        }
        this.f26547e.f26559d.add(animator);
        this.f26547e.f26560e.put(animator, str);
    }

    /* renamed from: f */
    public boolean m23071f(@NonNull AbstractC24302b abstractC24302b) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            m23067g((AnimatedVectorDrawable) drawable, abstractC24302b);
        }
        ArrayList<AbstractC24302b> arrayList = this.f26552j;
        if (arrayList == null || abstractC24302b == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(abstractC24302b);
        if (this.f26552j.size() == 0) {
            m23069d();
        }
        return zRemove;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62321d(drawable) : this.f26547e.f26557b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f26547e.f26556a | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62322e(drawable) : this.f26547e.f26557b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f26562d != null) {
            return new C4817d(this.f26562d.getConstantState());
        }
        return null;
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f26547e.f26557b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f26547e.f26557b.getIntrinsicWidth();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.getOpacity() : this.f26547e.f26557b.getOpacity();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62324g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayM26660q = C5942k.m26660q(resources, theme, attributeSet, C24301a.f86197e);
                    int resourceId = typedArrayM26660q.getResourceId(0, 0);
                    if (resourceId != 0) {
                        VectorDrawableCompat vectorDrawableCompatM23074b = VectorDrawableCompat.m23074b(resources, resourceId, theme);
                        vectorDrawableCompatM23074b.m23079g(false);
                        vectorDrawableCompatM23074b.setCallback(this.f26553k);
                        VectorDrawableCompat vectorDrawableCompat = this.f26547e.f26557b;
                        if (vectorDrawableCompat != null) {
                            vectorDrawableCompat.setCallback(null);
                        }
                        this.f26547e.f26557b = vectorDrawableCompatM23074b;
                    }
                    typedArrayM26660q.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, C24301a.f86198f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f26548f;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        m23070e(string, C24304d.m71721a(context, resourceId2));
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        this.f26547e.m23072a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f26562d;
        return drawable != null ? C21209a.m62325h(drawable) : this.f26547e.f26557b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f26562d;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f26547e.f26558c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.isStateful() : this.f26547e.f26557b.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f26547e.f26557b.setBounds(rect);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i14) {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.setLevel(i14) : this.f26547e.f26557b.setLevel(i14);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f26562d;
        return drawable != null ? drawable.setState(iArr) : this.f26547e.f26557b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setAlpha(i14);
        } else {
            this.f26547e.f26557b.setAlpha(i14);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62327j(drawable, z14);
        } else {
            this.f26547e.f26557b.setAutoMirrored(z14);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i14) {
        super.setChangingConfigurations(i14);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i14, PorterDuff.Mode mode) {
        super.setColorFilter(i14, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z14) {
        super.setFilterBitmap(z14);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f14, float f15) {
        super.setHotspot(f14, f15);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i14, int i15, int i16, int i17) {
        super.setHotspotBounds(i14, i15, i16, i17);
    }

    @Override // androidx.vectordrawable.graphics.drawable.VectorDrawableCommon, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i14) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62331n(drawable, i14);
        } else {
            this.f26547e.f26557b.setTint(i14);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62332o(drawable, colorStateList);
        } else {
            this.f26547e.f26557b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            C21209a.m62333p(drawable, mode);
        } else {
            this.f26547e.f26557b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z14, boolean z15) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            return drawable.setVisible(z14, z15);
        }
        this.f26547e.f26557b.setVisible(z14, z15);
        return super.setVisible(z14, z15);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.f26547e.f26558c.isStarted()) {
                return;
            }
            this.f26547e.f26558c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f26547e.f26558c.end();
        }
    }

    public AnimatedVectorDrawableCompat(Context context) {
        this(context, null, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f26562d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f26547e.f26557b.setColorFilter(colorFilter);
        }
    }

    /* renamed from: androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat$d */
    public static class C4817d extends Drawable.ConstantState {

        /* renamed from: a */
        public final Drawable.ConstantState f26561a;

        public C4817d(Drawable.ConstantState constantState) {
            this.f26561a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f26561a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f26561a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f26561a.newDrawable();
            animatedVectorDrawableCompat.f26562d = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f26553k);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f26561a.newDrawable(resources);
            animatedVectorDrawableCompat.f26562d = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f26553k);
            return animatedVectorDrawableCompat;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = new AnimatedVectorDrawableCompat();
            Drawable drawableNewDrawable = this.f26561a.newDrawable(resources, theme);
            animatedVectorDrawableCompat.f26562d = drawableNewDrawable;
            drawableNewDrawable.setCallback(animatedVectorDrawableCompat.f26553k);
            return animatedVectorDrawableCompat;
        }
    }

    public AnimatedVectorDrawableCompat(Context context, C4816c c4816c, Resources resources) {
        this.f26549g = null;
        this.f26551i = null;
        this.f26552j = null;
        C4814a c4814a = new C4814a();
        this.f26553k = c4814a;
        this.f26548f = context;
        if (c4816c != null) {
            this.f26547e = c4816c;
        } else {
            this.f26547e = new C4816c(context, c4816c, c4814a, resources);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}

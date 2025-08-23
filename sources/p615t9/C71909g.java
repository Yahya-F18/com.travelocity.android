package p615t9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PostProcessor;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p509p9.AbstractC59710c;
import p509p9.EnumC59715h;
import p568r9.EnumC63880b;
import p568r9.InterfaceC63879a;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a/\u0010\t\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0014\u001a\u00020\u000e*\u00020\u00118@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0019\u001a\u00020\u0016*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lr9/a;", "Landroid/graphics/PostProcessor;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lr9/a;)Landroid/graphics/PostProcessor;", "Lkotlin/Function0;", "", "onStart", "onEnd", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "b", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Lp9/c;", "Lp9/h;", "scale", "", "g", "(Lp9/c;Lp9/h;)I", "Lr9/b;", "e", "(Lr9/b;)I", "flag", "Landroid/graphics/Bitmap$Config;", "", PhoneLaunchActivity.TAG, "(Landroid/graphics/Bitmap$Config;)Z", "isHardware", "coil-gif_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: t9.g */
/* loaded from: classes12.dex */
public final class C71909g {

    /* compiled from: Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f288306a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f288307b;

        static {
            int[] iArr = new int[EnumC63880b.values().length];
            try {
                iArr[EnumC63880b.UNCHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63880b.TRANSLUCENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC63880b.OPAQUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f288306a = iArr;
            int[] iArr2 = new int[EnumC59715h.values().length];
            try {
                iArr2[EnumC59715h.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC59715h.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f288307b = iArr2;
        }
    }

    /* compiled from: Utils.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"t9/g$b", "Landroid/graphics/drawable/Animatable2$AnimationCallback;", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "", "onAnimationStart", "(Landroid/graphics/drawable/Drawable;)V", "onAnimationEnd", "coil-gif_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.g$b */
    public static final class b extends Animatable2.AnimationCallback {

        /* renamed from: a */
        public final /* synthetic */ Function0<Unit> f288308a;

        /* renamed from: b */
        public final /* synthetic */ Function0<Unit> f288309b;

        public b(Function0<Unit> function0, Function0<Unit> function02) {
            this.f288308a = function0;
            this.f288309b = function02;
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            Function0<Unit> function0 = this.f288309b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            Function0<Unit> function0 = this.f288308a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public static final Animatable2.AnimationCallback m224442b(Function0<Unit> function0, Function0<Unit> function02) {
        return new b(function0, function02);
    }

    @NotNull
    /* renamed from: c */
    public static final PostProcessor m224443c(@NotNull final InterfaceC63879a interfaceC63879a) {
        return new PostProcessor() { // from class: t9.f
            @Override // android.graphics.PostProcessor
            public final int onPostProcess(Canvas canvas) {
                return C71909g.m224444d(interfaceC63879a, canvas);
            }
        };
    }

    /* renamed from: d */
    public static final int m224444d(InterfaceC63879a interfaceC63879a, Canvas canvas) {
        return m224445e(interfaceC63879a.m198694a(canvas));
    }

    /* renamed from: e */
    public static final int m224445e(@NotNull EnumC63880b enumC63880b) {
        int i14 = a.f288306a[enumC63880b.ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return -3;
        }
        if (i14 == 3) {
            return -1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: f */
    public static final boolean m224446f(@NotNull Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }

    /* renamed from: g */
    public static final int m224447g(@NotNull AbstractC59710c abstractC59710c, @NotNull EnumC59715h enumC59715h) {
        if (abstractC59710c instanceof AbstractC59710c.a) {
            return ((AbstractC59710c.a) abstractC59710c).px;
        }
        int i14 = a.f288307b[enumC59715h.ordinal()];
        if (i14 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i14 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}

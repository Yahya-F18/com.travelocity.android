package kotlin;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42752a;
import p396l2.InterfaceC42755d;
import p437n2.C53611a;

/* compiled from: PlatformTypefaces.android.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\f*\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lc2/s0;", "", "<init>", "()V", "Landroid/graphics/Typeface;", "typeface", "Lc2/c0;", "variationSettings", "Landroid/content/Context;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Typeface;Lc2/c0;Landroid/content/Context;)Landroid/graphics/Typeface;", "", "b", "(Lc2/c0;Landroid/content/Context;)Ljava/lang/String;", "Ljava/lang/ThreadLocal;", "Landroid/graphics/Paint;", "Ljava/lang/ThreadLocal;", "threadLocalPaint", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.s0 */
/* loaded from: classes.dex */
public final class C7413s0 {

    /* renamed from: a */
    @NotNull
    public static final C7413s0 f38332a = new C7413s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static ThreadLocal<Paint> threadLocalPaint = new ThreadLocal<>();

    /* compiled from: PlatformTypefaces.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lc2/b0;", "setting", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/b0;)Ljava/lang/CharSequence;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: c2.s0$a */
    public static final class a extends Lambda implements Function1<InterfaceC7379b0, CharSequence> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC42755d f38334d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC42755d interfaceC42755d) {
            super(1);
            this.f38334d = interfaceC42755d;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(@NotNull InterfaceC7379b0 interfaceC7379b0) {
            return '\'' + interfaceC7379b0.m31053a() + "' " + interfaceC7379b0.m31055c(this.f38334d);
        }
    }

    /* renamed from: a */
    public final Typeface m31149a(Typeface typeface, @NotNull C7381c0 variationSettings, @NotNull Context context) {
        if (typeface == null) {
            return null;
        }
        if (variationSettings.m31060a().isEmpty()) {
            return typeface;
        }
        Paint paint = threadLocalPaint.get();
        if (paint == null) {
            paint = new Paint();
            threadLocalPaint.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(m31150b(variationSettings, context));
        return paint.getTypeface();
    }

    /* renamed from: b */
    public final String m31150b(C7381c0 c7381c0, Context context) {
        return C53611a.m168071e(c7381c0.m31060a(), null, null, null, 0, null, new a(C42752a.m134715a(context)), 31, null);
    }
}

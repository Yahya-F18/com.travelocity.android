package p804z9;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Typeface;
import com.airbnb.lottie.LottieDrawable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p341ja.C36311d;

/* compiled from: LottieDynamicProperties.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BÁ\u0001\b\u0000\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u0002\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u0002\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u00030\u0002\u0012\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u0002\u0012\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00030\u0002\u0012\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017B\u001b\b\u0016\u0012\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001f\u0010\u001eR \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010 R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R$\u0010\u000f\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010 R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010 R \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010 R \u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010 ¨\u0006("}, m122960d2 = {"Lz9/l;", "", "", "Lz9/n;", "", "intProperties", "Landroid/graphics/PointF;", "pointFProperties", "", "floatProperties", "Lja/d;", "scaleProperties", "Landroid/graphics/ColorFilter;", "colorFilterProperties", "", "intArrayProperties", "Landroid/graphics/Typeface;", "typefaceProperties", "Landroid/graphics/Bitmap;", "bitmapProperties", "", "charSequenceProperties", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "properties", "(Ljava/util/List;)V", "Lcom/airbnb/lottie/LottieDrawable;", CarConstants.KEY_DRAWABLE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/airbnb/lottie/LottieDrawable;)V", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.l */
/* loaded from: classes12.dex */
public final class C86943l {

    /* renamed from: j */
    public static final int f359095j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<Integer>> intProperties;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<PointF>> pointFProperties;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<Float>> floatProperties;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<C36311d>> scaleProperties;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<ColorFilter>> colorFilterProperties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<Object[]>> intArrayProperties;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<Typeface>> typefaceProperties;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<Bitmap>> bitmapProperties;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C86945n<CharSequence>> charSequenceProperties;

    public C86943l(@NotNull List<C86945n<Integer>> intProperties, @NotNull List<C86945n<PointF>> pointFProperties, @NotNull List<C86945n<Float>> floatProperties, @NotNull List<C86945n<C36311d>> scaleProperties, @NotNull List<C86945n<ColorFilter>> colorFilterProperties, @NotNull List<C86945n<Object[]>> intArrayProperties, @NotNull List<C86945n<Typeface>> typefaceProperties, @NotNull List<C86945n<Bitmap>> bitmapProperties, @NotNull List<C86945n<CharSequence>> charSequenceProperties) {
        Intrinsics.checkNotNullParameter(intProperties, "intProperties");
        Intrinsics.checkNotNullParameter(pointFProperties, "pointFProperties");
        Intrinsics.checkNotNullParameter(floatProperties, "floatProperties");
        Intrinsics.checkNotNullParameter(scaleProperties, "scaleProperties");
        Intrinsics.checkNotNullParameter(colorFilterProperties, "colorFilterProperties");
        Intrinsics.checkNotNullParameter(intArrayProperties, "intArrayProperties");
        Intrinsics.checkNotNullParameter(typefaceProperties, "typefaceProperties");
        Intrinsics.checkNotNullParameter(bitmapProperties, "bitmapProperties");
        Intrinsics.checkNotNullParameter(charSequenceProperties, "charSequenceProperties");
        this.intProperties = intProperties;
        this.pointFProperties = pointFProperties;
        this.floatProperties = floatProperties;
        this.scaleProperties = scaleProperties;
        this.colorFilterProperties = colorFilterProperties;
        this.intArrayProperties = intArrayProperties;
        this.typefaceProperties = typefaceProperties;
        this.bitmapProperties = bitmapProperties;
        this.charSequenceProperties = charSequenceProperties;
    }

    /* renamed from: a */
    public final void m272884a(@NotNull LottieDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Iterator<T> it = this.intProperties.iterator();
        while (it.hasNext()) {
            C86945n c86945n = (C86945n) it.next();
            drawable.m34813q(c86945n.getKeyPath(), c86945n.m272892c(), C86944m.m272889d(c86945n.m272890a()));
        }
        Iterator<T> it4 = this.pointFProperties.iterator();
        while (it4.hasNext()) {
            C86945n c86945n2 = (C86945n) it4.next();
            drawable.m34813q(c86945n2.getKeyPath(), c86945n2.m272892c(), C86944m.m272889d(c86945n2.m272890a()));
        }
        Iterator<T> it5 = this.floatProperties.iterator();
        while (it5.hasNext()) {
            C86945n c86945n3 = (C86945n) it5.next();
            drawable.m34813q(c86945n3.getKeyPath(), c86945n3.m272892c(), C86944m.m272889d(c86945n3.m272890a()));
        }
        Iterator<T> it6 = this.scaleProperties.iterator();
        while (it6.hasNext()) {
            C86945n c86945n4 = (C86945n) it6.next();
            drawable.m34813q(c86945n4.getKeyPath(), c86945n4.m272892c(), C86944m.m272889d(c86945n4.m272890a()));
        }
        Iterator<T> it7 = this.colorFilterProperties.iterator();
        while (it7.hasNext()) {
            C86945n c86945n5 = (C86945n) it7.next();
            drawable.m34813q(c86945n5.getKeyPath(), c86945n5.m272892c(), C86944m.m272889d(c86945n5.m272890a()));
        }
        Iterator<T> it8 = this.intArrayProperties.iterator();
        while (it8.hasNext()) {
            C86945n c86945n6 = (C86945n) it8.next();
            drawable.m34813q(c86945n6.getKeyPath(), c86945n6.m272892c(), C86944m.m272889d(c86945n6.m272890a()));
        }
        Iterator<T> it9 = this.typefaceProperties.iterator();
        while (it9.hasNext()) {
            C86945n c86945n7 = (C86945n) it9.next();
            drawable.m34813q(c86945n7.getKeyPath(), c86945n7.m272892c(), C86944m.m272889d(c86945n7.m272890a()));
        }
        Iterator<T> it10 = this.bitmapProperties.iterator();
        while (it10.hasNext()) {
            C86945n c86945n8 = (C86945n) it10.next();
            drawable.m34813q(c86945n8.getKeyPath(), c86945n8.m272892c(), C86944m.m272889d(c86945n8.m272890a()));
        }
        Iterator<T> it11 = this.charSequenceProperties.iterator();
        while (it11.hasNext()) {
            C86945n c86945n9 = (C86945n) it11.next();
            drawable.m34813q(c86945n9.getKeyPath(), c86945n9.m272892c(), C86944m.m272889d(c86945n9.m272890a()));
        }
    }

    /* renamed from: b */
    public final void m272885b(@NotNull LottieDrawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Iterator<T> it = this.intProperties.iterator();
        while (it.hasNext()) {
            C86945n c86945n = (C86945n) it.next();
            drawable.m34813q(c86945n.getKeyPath(), c86945n.m272892c(), null);
        }
        Iterator<T> it4 = this.pointFProperties.iterator();
        while (it4.hasNext()) {
            C86945n c86945n2 = (C86945n) it4.next();
            drawable.m34813q(c86945n2.getKeyPath(), c86945n2.m272892c(), null);
        }
        Iterator<T> it5 = this.floatProperties.iterator();
        while (it5.hasNext()) {
            C86945n c86945n3 = (C86945n) it5.next();
            drawable.m34813q(c86945n3.getKeyPath(), c86945n3.m272892c(), null);
        }
        Iterator<T> it6 = this.scaleProperties.iterator();
        while (it6.hasNext()) {
            C86945n c86945n4 = (C86945n) it6.next();
            drawable.m34813q(c86945n4.getKeyPath(), c86945n4.m272892c(), null);
        }
        Iterator<T> it7 = this.colorFilterProperties.iterator();
        while (it7.hasNext()) {
            C86945n c86945n5 = (C86945n) it7.next();
            drawable.m34813q(c86945n5.getKeyPath(), c86945n5.m272892c(), null);
        }
        Iterator<T> it8 = this.intArrayProperties.iterator();
        while (it8.hasNext()) {
            C86945n c86945n6 = (C86945n) it8.next();
            drawable.m34813q(c86945n6.getKeyPath(), c86945n6.m272892c(), null);
        }
        Iterator<T> it9 = this.typefaceProperties.iterator();
        while (it9.hasNext()) {
            C86945n c86945n7 = (C86945n) it9.next();
            drawable.m34813q(c86945n7.getKeyPath(), c86945n7.m272892c(), null);
        }
        Iterator<T> it10 = this.bitmapProperties.iterator();
        while (it10.hasNext()) {
            C86945n c86945n8 = (C86945n) it10.next();
            drawable.m34813q(c86945n8.getKeyPath(), c86945n8.m272892c(), null);
        }
        Iterator<T> it11 = this.charSequenceProperties.iterator();
        while (it11.hasNext()) {
            C86945n c86945n9 = (C86945n) it11.next();
            drawable.m34813q(c86945n9.getKeyPath(), c86945n9.m272892c(), null);
        }
    }

    public C86943l(@NotNull List<? extends C86945n<?>> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        List<? extends C86945n<?>> list = properties;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C86945n) obj).m272892c() instanceof Integer) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((C86945n) obj2).m272892c() instanceof PointF) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((C86945n) obj3).m272892c() instanceof Float) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : list) {
            if (((C86945n) obj4).m272892c() instanceof C36311d) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : list) {
            if (((C86945n) obj5).m272892c() instanceof ColorFilter) {
                arrayList5.add(obj5);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj6 : list) {
            if (((C86945n) obj6).m272892c() instanceof Object[]) {
                arrayList6.add(obj6);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj7 : list) {
            if (((C86945n) obj7).m272892c() instanceof Typeface) {
                arrayList7.add(obj7);
            }
        }
        ArrayList arrayList8 = new ArrayList();
        for (Object obj8 : list) {
            if (((C86945n) obj8).m272892c() instanceof Bitmap) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList();
        for (Object obj9 : list) {
            if (((C86945n) obj9).m272892c() instanceof CharSequence) {
                arrayList9.add(obj9);
            }
        }
        this(arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9);
    }
}

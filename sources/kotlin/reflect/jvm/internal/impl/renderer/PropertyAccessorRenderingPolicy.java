package kotlin.reflect.jvm.internal.impl.renderer;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public final class PropertyAccessorRenderingPolicy {

    /* renamed from: d */
    public static final PropertyAccessorRenderingPolicy f163258d = new PropertyAccessorRenderingPolicy("PRETTY", 0);

    /* renamed from: e */
    public static final PropertyAccessorRenderingPolicy f163259e = new PropertyAccessorRenderingPolicy("DEBUG", 1);

    /* renamed from: f */
    public static final PropertyAccessorRenderingPolicy f163260f = new PropertyAccessorRenderingPolicy(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ PropertyAccessorRenderingPolicy[] f163261g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f163262h;

    static {
        PropertyAccessorRenderingPolicy[] propertyAccessorRenderingPolicyArrM128537a = m128537a();
        f163261g = propertyAccessorRenderingPolicyArrM128537a;
        f163262h = EnumEntriesKt.m123683a(propertyAccessorRenderingPolicyArrM128537a);
    }

    public PropertyAccessorRenderingPolicy(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ PropertyAccessorRenderingPolicy[] m128537a() {
        return new PropertyAccessorRenderingPolicy[]{f163258d, f163259e, f163260f};
    }

    public static PropertyAccessorRenderingPolicy valueOf(String str) {
        return (PropertyAccessorRenderingPolicy) Enum.valueOf(PropertyAccessorRenderingPolicy.class, str);
    }

    public static PropertyAccessorRenderingPolicy[] values() {
        return (PropertyAccessorRenderingPolicy[]) f163261g.clone();
    }
}

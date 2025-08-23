package kotlin.reflect.jvm.internal.impl.renderer;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DescriptorRenderer.kt */
/* loaded from: classes11.dex */
public final class ParameterNameRenderingPolicy {

    /* renamed from: d */
    public static final ParameterNameRenderingPolicy f163253d = new ParameterNameRenderingPolicy("ALL", 0);

    /* renamed from: e */
    public static final ParameterNameRenderingPolicy f163254e = new ParameterNameRenderingPolicy("ONLY_NON_SYNTHESIZED", 1);

    /* renamed from: f */
    public static final ParameterNameRenderingPolicy f163255f = new ParameterNameRenderingPolicy(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

    /* renamed from: g */
    public static final /* synthetic */ ParameterNameRenderingPolicy[] f163256g;

    /* renamed from: h */
    public static final /* synthetic */ EnumEntries f163257h;

    static {
        ParameterNameRenderingPolicy[] parameterNameRenderingPolicyArrM128536a = m128536a();
        f163256g = parameterNameRenderingPolicyArrM128536a;
        f163257h = EnumEntriesKt.m123683a(parameterNameRenderingPolicyArrM128536a);
    }

    public ParameterNameRenderingPolicy(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ ParameterNameRenderingPolicy[] m128536a() {
        return new ParameterNameRenderingPolicy[]{f163253d, f163254e, f163255f};
    }

    public static ParameterNameRenderingPolicy valueOf(String str) {
        return (ParameterNameRenderingPolicy) Enum.valueOf(ParameterNameRenderingPolicy.class, str);
    }

    public static ParameterNameRenderingPolicy[] values() {
        return (ParameterNameRenderingPolicy[]) f163256g.clone();
    }
}

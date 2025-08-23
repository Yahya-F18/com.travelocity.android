package zr3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapperFlingBehavior.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR,\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\r\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000e\u0010\u000fRM\u0010\u001b\u001a8\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0006\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lzr3/f;", "", "<init>", "()V", "Lv/i;", "", "b", "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lv/i;", "SpringAnimationSpec", "Lkotlin/Function1;", "Lzr3/h;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function1;", "getMaximumFlingDistance$annotations", "MaximumFlingDistance", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "startIndex", "targetIndex", "d", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "SnapIndex", "lib_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.f */
/* loaded from: classes11.dex */
public final class C88490f {

    /* renamed from: a */
    @NotNull
    public static final C88490f f366331a = new C88490f();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC76910i<Float> SpringAnimationSpec = C76914j.m240972l(0.0f, 400.0f, null, 5, null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Function1<AbstractC88492h, Float> MaximumFlingDistance = a.f366336d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Function3<AbstractC88492h, Integer, Integer, Integer> SnapIndex = b.f366337d;

    /* renamed from: e */
    public static final int f366335e = 8;

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzr3/h;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.f$a */
    public static final class a extends Lambda implements Function1<AbstractC88492h, Float> {

        /* renamed from: d */
        public static final a f366336d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull AbstractC88492h it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Float.valueOf(Float.MAX_VALUE);
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lzr3/h;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "targetIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;II)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.f$b */
    public static final class b extends Lambda implements Function3<AbstractC88492h, Integer, Integer, Integer> {

        /* renamed from: d */
        public static final b f366337d = new b();

        public b() {
            super(3);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m278367a(@NotNull AbstractC88492h abstractC88492h, int i14, int i15) {
            Intrinsics.checkNotNullParameter(abstractC88492h, "<anonymous parameter 0>");
            return Integer.valueOf(i15);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Integer invoke(AbstractC88492h abstractC88492h, Integer num, Integer num2) {
            return m278367a(abstractC88492h, num.intValue(), num2.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function1<AbstractC88492h, Float> m278363a() {
        return MaximumFlingDistance;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<AbstractC88492h, Integer, Integer, Integer> m278364b() {
        return SnapIndex;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC76910i<Float> m278365c() {
        return SpringAnimationSpec;
    }
}

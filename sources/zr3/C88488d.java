package zr3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapperFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR)\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\nR)\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Lzr3/d;", "", "<init>", "()V", "Lkotlin/Function2;", "Lzr3/h;", "Lzr3/i;", "", "b", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Start", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Center", "d", "getEnd", "End", "lib_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.d */
/* loaded from: classes11.dex */
public final class C88488d {

    /* renamed from: a */
    @NotNull
    public static final C88488d f366290a = new C88488d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> Start = c.f366296d;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> Center = a.f366294d;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> End = b.f366295d;

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lzr3/h;", "layout", "Lzr3/i;", "item", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;Lzr3/i;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.d$a */
    public static final class a extends Lambda implements Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> {

        /* renamed from: d */
        public static final a f366294d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull AbstractC88492h layout, @NotNull SnapperLayoutItemInfo item) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(item, "item");
            return Integer.valueOf(layout.mo278328g() + (((layout.mo278327f() - layout.mo278328g()) - item.mo278338c()) / 2));
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lzr3/h;", "layout", "Lzr3/i;", "item", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;Lzr3/i;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.d$b */
    public static final class b extends Lambda implements Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> {

        /* renamed from: d */
        public static final b f366295d = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull AbstractC88492h layout, @NotNull SnapperLayoutItemInfo item) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(item, "item");
            return Integer.valueOf(layout.mo278327f() - item.mo278338c());
        }
    }

    /* compiled from: SnapperFlingBehavior.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lzr3/h;", "layout", "Lzr3/i;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;Lzr3/i;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.d$c */
    public static final class c extends Lambda implements Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> {

        /* renamed from: d */
        public static final c f366296d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull AbstractC88492h layout, @NotNull SnapperLayoutItemInfo snapperLayoutItemInfo) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(snapperLayoutItemInfo, "<anonymous parameter 1>");
            return Integer.valueOf(layout.mo278328g());
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> m278339a() {
        return Center;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> m278340b() {
        return Start;
    }
}

package wb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBannerType.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lwb3/e;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lwb3/e$a;", "Lwb3/e$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wb3.e */
/* loaded from: classes7.dex */
public abstract class AbstractC79142e {

    /* renamed from: a */
    public static final int f325977a = 0;

    /* compiled from: EGDSBannerType.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lwb3/e$a;", "Lwb3/e;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wb3.e$a */
    public static final class a extends AbstractC79142e {

        /* renamed from: b */
        @NotNull
        public static final a f325978b = new a();

        /* renamed from: c */
        public static final int f325979c = 0;

        public a() {
            super(null);
        }
    }

    /* compiled from: EGDSBannerType.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lwb3/e$b;", "Lwb3/e;", "Lwb3/b;", "layout", "<init>", "(Lwb3/b;)V", "b", "Lwb3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb3/b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: wb3.e$b */
    public static final class b extends AbstractC79142e {

        /* renamed from: c */
        public static final int f325980c = 0;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EnumC79139b layout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull EnumC79139b layout) {
            super(null);
            Intrinsics.checkNotNullParameter(layout, "layout");
            this.layout = layout;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EnumC79139b getLayout() {
            return this.layout;
        }
    }

    public /* synthetic */ AbstractC79142e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC79142e() {
    }
}

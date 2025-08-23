package gh2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.ReviewItem;

/* compiled from: ReviewsListItem.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lgh2/p;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgh2/p$a;", "Lgh2/p$b;", "Lgh2/p$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gh2.p */
/* loaded from: classes19.dex */
public abstract class AbstractC30062p {

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lgh2/p$a;", "Lgh2/p;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lsy/jv$p;", "photos", "<init>", "(ILjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.p$a */
    public static final class a extends AbstractC30062p {

        /* renamed from: a, reason: from kotlin metadata */
        public final int index;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<ReviewItem.Photo> photos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, @NotNull List<ReviewItem.Photo> photos) {
            super(null);
            Intrinsics.checkNotNullParameter(photos, "photos");
            this.index = i14;
            this.photos = photos;
        }

        /* renamed from: a, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        @NotNull
        /* renamed from: b */
        public final List<ReviewItem.Photo> m89663b() {
            return this.photos;
        }
    }

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lgh2/p$b;", "Lgh2/p;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.p$b */
    public static final class b extends AbstractC30062p {

        /* renamed from: a */
        @NotNull
        public static final b f112148a = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: ReviewsListItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lgh2/p$c;", "Lgh2/p;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gh2.p$c */
    public static final class c extends AbstractC30062p {

        /* renamed from: a */
        @NotNull
        public static final c f112149a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ AbstractC30062p(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC30062p() {
    }
}

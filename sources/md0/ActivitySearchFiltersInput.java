package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchFiltersInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00050\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR.\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001aR.\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00050\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001aR(\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u0019\u0012\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u001aR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\"\u0010\u001aR%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0019\u001a\u0004\b#\u0010\u001a¨\u0006$"}, m122960d2 = {"Lmd0/m4;", "", "Lma/w0;", "", "activityId", "", "Lmd0/z0;", Constants.DEEPLINK_CATEGORIES_KEY, "categoryKeys", "keyword", "regionId", "Lmd0/u4;", "selections", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "getCategories$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getCategoryKeys$annotations", "d", "getKeyword$annotations", "e", PhoneLaunchActivity.TAG, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.m4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ActivitySearchFiltersInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> activityId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC51831z0>> categories;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> categoryKeys;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> keyword;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> regionId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> selections;

    public ActivitySearchFiltersInput() {
        this(null, null, null, null, null, null, 63, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m153661a() {
        return this.activityId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<EnumC51831z0>> m153662b() {
        return this.categories;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m153663c() {
        return this.categoryKeys;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m153664d() {
        return this.keyword;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m153665e() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitySearchFiltersInput)) {
            return false;
        }
        ActivitySearchFiltersInput activitySearchFiltersInput = (ActivitySearchFiltersInput) other;
        return Intrinsics.m123810e(this.activityId, activitySearchFiltersInput.activityId) && Intrinsics.m123810e(this.categories, activitySearchFiltersInput.categories) && Intrinsics.m123810e(this.categoryKeys, activitySearchFiltersInput.categoryKeys) && Intrinsics.m123810e(this.keyword, activitySearchFiltersInput.keyword) && Intrinsics.m123810e(this.regionId, activitySearchFiltersInput.regionId) && Intrinsics.m123810e(this.selections, activitySearchFiltersInput.selections);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<ActivitySelectedValueInput>> m153666f() {
        return this.selections;
    }

    public int hashCode() {
        return (((((((((this.activityId.hashCode() * 31) + this.categories.hashCode()) * 31) + this.categoryKeys.hashCode()) * 31) + this.keyword.hashCode()) * 31) + this.regionId.hashCode()) * 31) + this.selections.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivitySearchFiltersInput(activityId=" + this.activityId + ", categories=" + this.categories + ", categoryKeys=" + this.categoryKeys + ", keyword=" + this.keyword + ", regionId=" + this.regionId + ", selections=" + this.selections + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ActivitySearchFiltersInput(@NotNull AbstractC46506w0<String> activityId, @NotNull AbstractC46506w0<? extends List<? extends EnumC51831z0>> categories, @NotNull AbstractC46506w0<? extends List<String>> categoryKeys, @NotNull AbstractC46506w0<String> keyword, @NotNull AbstractC46506w0<String> regionId, @NotNull AbstractC46506w0<? extends List<ActivitySelectedValueInput>> selections) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(categoryKeys, "categoryKeys");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(regionId, "regionId");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.activityId = activityId;
        this.categories = categories;
        this.categoryKeys = categoryKeys;
        this.keyword = keyword;
        this.regionId = regionId;
        this.selections = selections;
    }

    public /* synthetic */ ActivitySearchFiltersInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}

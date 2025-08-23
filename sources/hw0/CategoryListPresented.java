package hw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CategoryListPresented.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u0000 02\u00020\u0001:\u00011B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, m122960d2 = {"Lhw0/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lhw0/e;", "event", "Lhw0/f;", "experience", "Lhw0/a;", "additionalContext", "", "Lhw0/c;", "categoryList", "<init>", "(Lhw0/e;Lhw0/f;Lhw0/a;[Lhw0/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lhw0/e;", "getEvent", "()Lhw0/e;", "setEvent", "(Lhw0/e;)V", "e", "Lhw0/f;", "getExperience", "()Lhw0/f;", "setExperience", "(Lhw0/f;)V", PhoneLaunchActivity.TAG, "Lhw0/a;", "getAdditionalContext", "()Lhw0/a;", "setAdditionalContext", "(Lhw0/a;)V", "g", "[Lhw0/c;", "getCategoryList", "()[Lhw0/c;", "setCategoryList", "([Lhw0/c;)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw0.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CategoryListPresented implements Event {

    /* renamed from: i */
    public static final int f125047i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("category_list")
    public CategoryListItem[] categoryList;

    public CategoryListPresented(@NotNull Event event, @NotNull Experience experience, AdditionalContext additionalContext, CategoryListItem[] categoryListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.categoryList = categoryListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryListPresented)) {
            return false;
        }
        CategoryListPresented categoryListPresented = (CategoryListPresented) other;
        return Intrinsics.m123810e(this.event, categoryListPresented.event) && Intrinsics.m123810e(this.experience, categoryListPresented.experience) && Intrinsics.m123810e(this.additionalContext, categoryListPresented.additionalContext) && Intrinsics.m123810e(this.categoryList, categoryListPresented.categoryList);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode2 = (iHashCode + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        CategoryListItem[] categoryListItemArr = this.categoryList;
        return iHashCode2 + (categoryListItemArr != null ? Arrays.hashCode(categoryListItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "CategoryListPresented(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", categoryList=" + Arrays.toString(this.categoryList) + ")";
    }
}

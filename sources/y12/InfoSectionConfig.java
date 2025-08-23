package y12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InfoSectionConfig.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001b\u0010%R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b&\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010'\u001a\u0004\b#\u0010(R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u001f\u0010\"¨\u0006)"}, m122960d2 = {"Ly12/e0;", "", "Ly12/v0;", "title", "", "Ly12/r0;", "subTitle", "Ly12/k;", "badge", "Ly12/m;", OTUXParamsKeys.OT_UX_LINKS, "Ly12/j;", "descriptions", "Ly12/o;", OTUXParamsKeys.OT_UX_BUTTONS, "<init>", "(Ly12/v0;Ljava/util/List;Ly12/k;Ljava/util/List;Ly12/j;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ly12/v0;", PhoneLaunchActivity.TAG, "()Ly12/v0;", "b", "Ljava/util/List;", "e", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly12/k;", "()Ly12/k;", "d", "Ly12/j;", "()Ly12/j;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.e0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InfoSectionConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Title title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<SubTitle> subTitle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSStandardBadge badge;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ExperimentalAction> links;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Descriptions descriptions;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ExperimentalButton> buttons;

    public InfoSectionConfig(Title title, List<SubTitle> list, EGDSStandardBadge eGDSStandardBadge, List<ExperimentalAction> list2, Descriptions descriptions, @NotNull List<ExperimentalButton> buttons) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.title = title;
        this.subTitle = list;
        this.badge = eGDSStandardBadge;
        this.links = list2;
        this.descriptions = descriptions;
        this.buttons = buttons;
    }

    /* renamed from: a, reason: from getter */
    public final EGDSStandardBadge getBadge() {
        return this.badge;
    }

    @NotNull
    /* renamed from: b */
    public final List<ExperimentalButton> m266307b() {
        return this.buttons;
    }

    /* renamed from: c, reason: from getter */
    public final Descriptions getDescriptions() {
        return this.descriptions;
    }

    /* renamed from: d */
    public final List<ExperimentalAction> m266309d() {
        return this.links;
    }

    /* renamed from: e */
    public final List<SubTitle> m266310e() {
        return this.subTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfoSectionConfig)) {
            return false;
        }
        InfoSectionConfig infoSectionConfig = (InfoSectionConfig) other;
        return Intrinsics.m123810e(this.title, infoSectionConfig.title) && Intrinsics.m123810e(this.subTitle, infoSectionConfig.subTitle) && Intrinsics.m123810e(this.badge, infoSectionConfig.badge) && Intrinsics.m123810e(this.links, infoSectionConfig.links) && Intrinsics.m123810e(this.descriptions, infoSectionConfig.descriptions) && Intrinsics.m123810e(this.buttons, infoSectionConfig.buttons);
    }

    /* renamed from: f, reason: from getter */
    public final Title getTitle() {
        return this.title;
    }

    public int hashCode() {
        Title title = this.title;
        int iHashCode = (title == null ? 0 : title.hashCode()) * 31;
        List<SubTitle> list = this.subTitle;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        EGDSStandardBadge eGDSStandardBadge = this.badge;
        int iHashCode3 = (iHashCode2 + (eGDSStandardBadge == null ? 0 : eGDSStandardBadge.hashCode())) * 31;
        List<ExperimentalAction> list2 = this.links;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Descriptions descriptions = this.descriptions;
        return ((iHashCode4 + (descriptions != null ? descriptions.hashCode() : 0)) * 31) + this.buttons.hashCode();
    }

    @NotNull
    public String toString() {
        return "InfoSectionConfig(title=" + this.title + ", subTitle=" + this.subTitle + ", badge=" + this.badge + ", links=" + this.links + ", descriptions=" + this.descriptions + ", buttons=" + this.buttons + ")";
    }
}

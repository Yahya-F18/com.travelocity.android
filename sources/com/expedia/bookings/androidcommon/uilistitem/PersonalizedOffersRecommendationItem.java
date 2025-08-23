package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p326iw.OffersRecommendationsModuleQuery;
import uz2.AbstractC76863d;

/* compiled from: PersonalizedOffersRecommendationItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J`\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b+\u0010\u0015R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b\f\u0010\u0013R\u0017\u0010\r\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b\r\u0010\u0013R\u001a\u0010-\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/PersonalizedOffersRecommendationItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/TemplateComponentItem;", "Luz2/d;", "Liw/a$b;", "result", "", "showStarIcon", "", "id", "templateComponentId", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "isLoading", "isFnFVersion", "<init>", "(Luz2/d;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "component1", "()Luz2/d;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "copy", "(Luz2/d;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/expedia/bookings/androidcommon/uilistitem/PersonalizedOffersRecommendationItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "getResult", "Z", "getShowStarIcon", "Ljava/lang/String;", "getId", "getTemplateComponentId", "getPayloadId", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PersonalizedOffersRecommendationItem extends TemplateComponentItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;
    private final boolean isFnFVersion;
    private final boolean isLoading;
    private final String payloadId;

    @NotNull
    private final AbstractC76863d<OffersRecommendationsModuleQuery.Data> result;
    private final boolean showStarIcon;
    private final String templateComponentId;

    public /* synthetic */ PersonalizedOffersRecommendationItem(AbstractC76863d abstractC76863d, boolean z14, String str, String str2, String str3, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? UIListItemIds.ALTERNATE_PROPERTIES_RECOMMENDATIONS : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3, z15, (i14 & 64) != 0 ? false : z16);
    }

    public static /* synthetic */ PersonalizedOffersRecommendationItem copy$default(PersonalizedOffersRecommendationItem personalizedOffersRecommendationItem, AbstractC76863d abstractC76863d, boolean z14, String str, String str2, String str3, boolean z15, boolean z16, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC76863d = personalizedOffersRecommendationItem.result;
        }
        if ((i14 & 2) != 0) {
            z14 = personalizedOffersRecommendationItem.showStarIcon;
        }
        if ((i14 & 4) != 0) {
            str = personalizedOffersRecommendationItem.id;
        }
        if ((i14 & 8) != 0) {
            str2 = personalizedOffersRecommendationItem.templateComponentId;
        }
        if ((i14 & 16) != 0) {
            str3 = personalizedOffersRecommendationItem.payloadId;
        }
        if ((i14 & 32) != 0) {
            z15 = personalizedOffersRecommendationItem.isLoading;
        }
        if ((i14 & 64) != 0) {
            z16 = personalizedOffersRecommendationItem.isFnFVersion;
        }
        boolean z17 = z15;
        boolean z18 = z16;
        String str4 = str3;
        String str5 = str;
        return personalizedOffersRecommendationItem.copy(abstractC76863d, z14, str5, str2, str4, z17, z18);
    }

    @NotNull
    public final AbstractC76863d<OffersRecommendationsModuleQuery.Data> component1() {
        return this.result;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getShowStarIcon() {
        return this.showStarIcon;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTemplateComponentId() {
        return this.templateComponentId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    @NotNull
    public final PersonalizedOffersRecommendationItem copy(@NotNull AbstractC76863d<OffersRecommendationsModuleQuery.Data> result, boolean showStarIcon, @NotNull String id4, String templateComponentId, String payloadId, boolean isLoading, boolean isFnFVersion) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new PersonalizedOffersRecommendationItem(result, showStarIcon, id4, templateComponentId, payloadId, isLoading, isFnFVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalizedOffersRecommendationItem)) {
            return false;
        }
        PersonalizedOffersRecommendationItem personalizedOffersRecommendationItem = (PersonalizedOffersRecommendationItem) other;
        return Intrinsics.m123810e(this.result, personalizedOffersRecommendationItem.result) && this.showStarIcon == personalizedOffersRecommendationItem.showStarIcon && Intrinsics.m123810e(this.id, personalizedOffersRecommendationItem.id) && Intrinsics.m123810e(this.templateComponentId, personalizedOffersRecommendationItem.templateComponentId) && Intrinsics.m123810e(this.payloadId, personalizedOffersRecommendationItem.payloadId) && this.isLoading == personalizedOffersRecommendationItem.isLoading && this.isFnFVersion == personalizedOffersRecommendationItem.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getPayloadId() {
        return this.payloadId;
    }

    @NotNull
    public final AbstractC76863d<OffersRecommendationsModuleQuery.Data> getResult() {
        return this.result;
    }

    public final boolean getShowStarIcon() {
        return this.showStarIcon;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    public String getTemplateComponentId() {
        return this.templateComponentId;
    }

    public int hashCode() {
        int iHashCode = ((((this.result.hashCode() * 31) + Boolean.hashCode(this.showStarIcon)) * 31) + this.id.hashCode()) * 31;
        String str = this.templateComponentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.payloadId;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.isFnFVersion);
    }

    public final boolean isFnFVersion() {
        return this.isFnFVersion;
    }

    @Override // com.expedia.bookings.androidcommon.uilistitem.TemplateComponentItem
    /* renamed from: isLoading */
    public boolean getIsLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "PersonalizedOffersRecommendationItem(result=" + this.result + ", showStarIcon=" + this.showStarIcon + ", id=" + this.id + ", templateComponentId=" + this.templateComponentId + ", payloadId=" + this.payloadId + ", isLoading=" + this.isLoading + ", isFnFVersion=" + this.isFnFVersion + ")";
    }

    public PersonalizedOffersRecommendationItem(@NotNull AbstractC76863d<OffersRecommendationsModuleQuery.Data> result, boolean z14, @NotNull String id4, String str, String str2, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(id4, "id");
        this.result = result;
        this.showStarIcon = z14;
        this.id = id4;
        this.templateComponentId = str;
        this.payloadId = str2;
        this.isLoading = z15;
        this.isFnFVersion = z16;
        this.blockViewType = BlockViewType.ALTERNATE_PROPERTIES_RECOMMENDATIONS;
    }
}

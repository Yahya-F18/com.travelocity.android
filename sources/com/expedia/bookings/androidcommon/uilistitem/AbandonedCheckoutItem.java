package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.featureconfig.SatelliteFeatureConfigManager;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.EnumC74869a;
import u62.PrepareCheckoutState;
import us.HomeCard;

/* compiled from: AbandonedCheckoutItem.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b \u0010\u0016R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\f\u0010\"R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u000f\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b&\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\u0010\u0010\"R\u0017\u0010\u0011\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b'\u0010\"R\u001a\u0010)\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "heading", "Lus/f;", "card", "Lss/a$a;", "abandonedCheckoutPriceDetails", "Lu62/j0;", "prepareCheckoutState", "abandonedCheckoutId", "", "isErrorState", "Lu62/a;", SatelliteFeatureConfigManager.PREFS_SUPPORTED_FEATURE_SET, "id", "isFnFVersion", "shouldAddBottomPadding", "<init>", "(Ljava/lang/String;Lus/f;Lss/a$a;Lu62/j0;Ljava/lang/String;ZLu62/a;Ljava/lang/String;ZZ)V", "Ljava/lang/String;", "getHeading", "()Ljava/lang/String;", "Lus/f;", "getCard", "()Lus/f;", "Lss/a$a;", "getAbandonedCheckoutPriceDetails", "()Lss/a$a;", "Lu62/j0;", "getPrepareCheckoutState", "()Lu62/j0;", "getAbandonedCheckoutId", "Z", "()Z", "Lu62/a;", "getSupportedFeatures", "()Lu62/a;", "getId", "getShouldAddBottomPadding", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AbandonedCheckoutItem implements StorefrontItem {
    public static final int $stable = 0;
    private final String abandonedCheckoutId;
    private final AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails;

    @NotNull
    private final BlockViewType blockViewType;
    private final HomeCard card;
    private final String heading;

    @NotNull
    private final String id;
    private final boolean isErrorState;
    private final boolean isFnFVersion;
    private final PrepareCheckoutState prepareCheckoutState;
    private final boolean shouldAddBottomPadding;
    private final EnumC74869a supportedFeatures;

    public AbandonedCheckoutItem(String str, HomeCard c76344f, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails aVar, PrepareCheckoutState c74888j0, String str2, boolean z14, EnumC74869a enumC74869a, @NotNull String id4, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.heading = str;
        this.card = c76344f;
        this.abandonedCheckoutPriceDetails = aVar;
        this.prepareCheckoutState = c74888j0;
        this.abandonedCheckoutId = str2;
        this.isErrorState = z14;
        this.supportedFeatures = enumC74869a;
        this.id = id4;
        this.isFnFVersion = z15;
        this.shouldAddBottomPadding = z16;
        this.blockViewType = BlockViewType.ABANDONED_CHECKOUT;
    }

    public final String getAbandonedCheckoutId() {
        return this.abandonedCheckoutId;
    }

    public final AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails getAbandonedCheckoutPriceDetails() {
        return this.abandonedCheckoutPriceDetails;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    public final HomeCard getCard() {
        return this.card;
    }

    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final PrepareCheckoutState getPrepareCheckoutState() {
        return this.prepareCheckoutState;
    }

    public final boolean getShouldAddBottomPadding() {
        return this.shouldAddBottomPadding;
    }

    public final EnumC74869a getSupportedFeatures() {
        return this.supportedFeatures;
    }

    /* renamed from: isErrorState, reason: from getter */
    public final boolean getIsErrorState() {
        return this.isErrorState;
    }

    /* renamed from: isFnFVersion, reason: from getter */
    public final boolean getIsFnFVersion() {
        return this.isFnFVersion;
    }

    public /* synthetic */ AbandonedCheckoutItem(String str, HomeCard c76344f, AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails aVar, PrepareCheckoutState c74888j0, String str2, boolean z14, EnumC74869a enumC74869a, String str3, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : c76344f, (i14 & 4) != 0 ? null : aVar, c74888j0, (i14 & 16) != 0 ? null : str2, (i14 & 32) != 0 ? false : z14, (i14 & 64) != 0 ? null : enumC74869a, (i14 & 128) != 0 ? UIListItemIds.ABANDONED_CHECKOUT : str3, (i14 & 256) != 0 ? false : z15, (i14 & 512) != 0 ? false : z16);
    }
}

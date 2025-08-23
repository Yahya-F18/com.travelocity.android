package com.p063eg.shareduicomponents.pricesummary;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessageActionTrigger;
import qr1.C62959d;

/* compiled from: PriceSummaryData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u0019\u0010!¨\u0006\""}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/l3;", "", "", GrowthMobileProviderImpl.MESSAGE, "styling", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", "Loy/o7;", "actions", "", "beforeLead", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqr1/d;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqr1/d;", "()Lqr1/d;", "Ljava/util/List;", "()Ljava/util/List;", "Z", "()Z", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.pricesummary.l3, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SecondaryMessage {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String styling;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<LodgingEnrichedMessageActionTrigger> actions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean beforeLead;

    public SecondaryMessage(@NotNull String message, String str, C62959d c62959d, List<LodgingEnrichedMessageActionTrigger> list, boolean z14) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.message = message;
        this.styling = str;
        this.icon = c62959d;
        this.actions = list;
        this.beforeLead = z14;
    }

    /* renamed from: a */
    public final List<LodgingEnrichedMessageActionTrigger> m36900a() {
        return this.actions;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getBeforeLead() {
        return this.beforeLead;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: e, reason: from getter */
    public final String getStyling() {
        return this.styling;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondaryMessage)) {
            return false;
        }
        SecondaryMessage secondaryMessage = (SecondaryMessage) other;
        return Intrinsics.m123810e(this.message, secondaryMessage.message) && Intrinsics.m123810e(this.styling, secondaryMessage.styling) && Intrinsics.m123810e(this.icon, secondaryMessage.icon) && Intrinsics.m123810e(this.actions, secondaryMessage.actions) && this.beforeLead == secondaryMessage.beforeLead;
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        String str = this.styling;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C62959d c62959d = this.icon;
        int iHashCode3 = (iHashCode2 + (c62959d == null ? 0 : c62959d.hashCode())) * 31;
        List<LodgingEnrichedMessageActionTrigger> list = this.actions;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + Boolean.hashCode(this.beforeLead);
    }

    @NotNull
    public String toString() {
        return "SecondaryMessage(message=" + this.message + ", styling=" + this.styling + ", icon=" + this.icon + ", actions=" + this.actions + ", beforeLead=" + this.beforeLead + ")";
    }

    public /* synthetic */ SecondaryMessage(String str, String str2, C62959d c62959d, List list, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : c62959d, (i14 & 8) != 0 ? null : list, (i14 & 16) != 0 ? false : z14);
    }
}

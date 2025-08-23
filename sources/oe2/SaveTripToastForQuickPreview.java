package oe2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68193r;

/* compiled from: QuickPreviewUiState.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Loe2/i;", "", "Lsb3/r;", "type", "", GrowthMobileProviderImpl.MESSAGE, "action", "Lkotlin/Function0;", "", "actionHandler", "<init>", "(Lsb3/r;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsb3/r;", "d", "()Lsb3/r;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oe2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SaveTripToastForQuickPreview {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC68193r type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String action;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Function0<Unit> actionHandler;

    public SaveTripToastForQuickPreview(@NotNull EnumC68193r type, @NotNull String message, String str, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        this.type = type;
        this.message = message;
        this.action = str;
        this.actionHandler = function0;
    }

    /* renamed from: a, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* renamed from: b */
    public final Function0<Unit> m179280b() {
        return this.actionHandler;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC68193r getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveTripToastForQuickPreview)) {
            return false;
        }
        SaveTripToastForQuickPreview saveTripToastForQuickPreview = (SaveTripToastForQuickPreview) other;
        return this.type == saveTripToastForQuickPreview.type && Intrinsics.m123810e(this.message, saveTripToastForQuickPreview.message) && Intrinsics.m123810e(this.action, saveTripToastForQuickPreview.action) && Intrinsics.m123810e(this.actionHandler, saveTripToastForQuickPreview.actionHandler);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.message.hashCode()) * 31;
        String str = this.action;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.actionHandler;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SaveTripToastForQuickPreview(type=" + this.type + ", message=" + this.message + ", action=" + this.action + ", actionHandler=" + this.actionHandler + ")";
    }
}

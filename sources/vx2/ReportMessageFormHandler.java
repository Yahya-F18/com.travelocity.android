package vx2;

import androidx.compose.material.C2738f2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lvx2/e0;", "", "", "openFormText", "Landroidx/compose/material/f2;", "bottomSheetState", "<init>", "(Ljava/lang/String;Landroidx/compose/material/f2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Landroidx/compose/material/f2;", "()Landroidx/compose/material/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/material/f2;)V", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.e0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ReportMessageFormHandler {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String openFormText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public C2738f2 bottomSheetState;

    public ReportMessageFormHandler(@NotNull String openFormText, C2738f2 c2738f2) {
        Intrinsics.checkNotNullParameter(openFormText, "openFormText");
        this.openFormText = openFormText;
        this.bottomSheetState = c2738f2;
    }

    /* renamed from: a, reason: from getter */
    public final C2738f2 getBottomSheetState() {
        return this.bottomSheetState;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOpenFormText() {
        return this.openFormText;
    }

    /* renamed from: c */
    public final void m246475c(C2738f2 c2738f2) {
        this.bottomSheetState = c2738f2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReportMessageFormHandler)) {
            return false;
        }
        ReportMessageFormHandler reportMessageFormHandler = (ReportMessageFormHandler) other;
        return Intrinsics.m123810e(this.openFormText, reportMessageFormHandler.openFormText) && Intrinsics.m123810e(this.bottomSheetState, reportMessageFormHandler.bottomSheetState);
    }

    public int hashCode() {
        int iHashCode = this.openFormText.hashCode() * 31;
        C2738f2 c2738f2 = this.bottomSheetState;
        return iHashCode + (c2738f2 == null ? 0 : c2738f2.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReportMessageFormHandler(openFormText=" + this.openFormText + ", bottomSheetState=" + this.bottomSheetState + ")";
    }
}

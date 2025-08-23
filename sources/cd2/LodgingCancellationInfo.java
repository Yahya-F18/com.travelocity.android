package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.sn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcd2/i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", "()Lmd0/sn3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingCancellationInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingCancellationInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: b, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCancellationInfo)) {
            return false;
        }
        LodgingCancellationInfo lodgingCancellationInfo = (LodgingCancellationInfo) other;
        return Intrinsics.m123810e(this.text, lodgingCancellationInfo.text) && this.theme == lodgingCancellationInfo.theme;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        sn3 sn3Var = this.theme;
        return iHashCode + (sn3Var != null ? sn3Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingCancellationInfo(text=" + this.text + ", theme=" + this.theme + ")";
    }

    public LodgingCancellationInfo(String str, sn3 sn3Var) {
        this.text = str;
        this.theme = sn3Var;
    }

    public /* synthetic */ LodgingCancellationInfo(String str, sn3 sn3Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : sn3Var);
    }
}

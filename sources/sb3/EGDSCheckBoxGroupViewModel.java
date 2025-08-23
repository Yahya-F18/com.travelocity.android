package sb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCheckBoxGroupViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsb3/f;", "", "", "Lsb3/g;", "checkboxAttributes", "", "heading", "<init>", "(Ljava/util/List;Ljava/lang/CharSequence;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.f, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSCheckBoxGroupViewModel {

    /* renamed from: c */
    public static final int f272745c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSCheckboxAttributes> checkboxAttributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final CharSequence heading;

    public EGDSCheckBoxGroupViewModel(@NotNull List<EGDSCheckboxAttributes> checkboxAttributes, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(checkboxAttributes, "checkboxAttributes");
        this.checkboxAttributes = checkboxAttributes;
        this.heading = charSequence;
    }

    @NotNull
    /* renamed from: a */
    public final List<EGDSCheckboxAttributes> m213917a() {
        return this.checkboxAttributes;
    }

    /* renamed from: b, reason: from getter */
    public final CharSequence getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSCheckBoxGroupViewModel)) {
            return false;
        }
        EGDSCheckBoxGroupViewModel eGDSCheckBoxGroupViewModel = (EGDSCheckBoxGroupViewModel) other;
        return Intrinsics.m123810e(this.checkboxAttributes, eGDSCheckBoxGroupViewModel.checkboxAttributes) && Intrinsics.m123810e(this.heading, eGDSCheckBoxGroupViewModel.heading);
    }

    public int hashCode() {
        int iHashCode = this.checkboxAttributes.hashCode() * 31;
        CharSequence charSequence = this.heading;
        return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSCheckBoxGroupViewModel(checkboxAttributes=" + this.checkboxAttributes + ", heading=" + ((Object) this.heading) + ")";
    }

    public /* synthetic */ EGDSCheckBoxGroupViewModel(List list, CharSequence charSequence, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? null : charSequence);
    }
}

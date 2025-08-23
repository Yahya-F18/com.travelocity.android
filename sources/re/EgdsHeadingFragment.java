package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.um0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsHeadingFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lre/nt;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/um0;", "headingType", "<init>", "(Ljava/lang/String;Lmd0/um0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lmd0/um0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/um0;", "getHeadingType$annotations", "()V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.nt, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsHeadingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final um0 headingType;

    public EgdsHeadingFragment(@NotNull String text, um0 um0Var) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.headingType = um0Var;
    }

    /* renamed from: a, reason: from getter */
    public final um0 getHeadingType() {
        return this.headingType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsHeadingFragment)) {
            return false;
        }
        EgdsHeadingFragment egdsHeadingFragment = (EgdsHeadingFragment) other;
        return Intrinsics.m123810e(this.text, egdsHeadingFragment.text) && this.headingType == egdsHeadingFragment.headingType;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        um0 um0Var = this.headingType;
        return iHashCode + (um0Var == null ? 0 : um0Var.hashCode());
    }

    @NotNull
    public String toString() {
        return "EgdsHeadingFragment(text=" + this.text + ", headingType=" + this.headingType + ")";
    }
}

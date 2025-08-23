package be3;

import androidx.compose.p019ui.Modifier;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamTabWithIconAndTextItem.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u0013\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lbe3/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "iconResource", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "<init>", "(Ljava/lang/String;ILandroidx/compose/ui/Modifier;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "Z", "()Z", "landing-optimization_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: be3.a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTeamTabWithIconAndTextItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int iconResource;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Modifier modifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public EGDSTeamTabWithIconAndTextItem(@NotNull String text, int i14, @NotNull Modifier modifier, boolean z14) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        this.text = text;
        this.iconResource = i14;
        this.modifier = modifier;
        this.enabled = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: b, reason: from getter */
    public final int getIconResource() {
        return this.iconResource;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Modifier getModifier() {
        return this.modifier;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamTabWithIconAndTextItem)) {
            return false;
        }
        EGDSTeamTabWithIconAndTextItem eGDSTeamTabWithIconAndTextItem = (EGDSTeamTabWithIconAndTextItem) other;
        return Intrinsics.m123810e(this.text, eGDSTeamTabWithIconAndTextItem.text) && this.iconResource == eGDSTeamTabWithIconAndTextItem.iconResource && Intrinsics.m123810e(this.modifier, eGDSTeamTabWithIconAndTextItem.modifier) && this.enabled == eGDSTeamTabWithIconAndTextItem.enabled;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + Integer.hashCode(this.iconResource)) * 31) + this.modifier.hashCode()) * 31;
        boolean z14 = this.enabled;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return iHashCode + i14;
    }

    @NotNull
    public String toString() {
        return "EGDSTeamTabWithIconAndTextItem(text=" + this.text + ", iconResource=" + this.iconResource + ", modifier=" + this.modifier + ", enabled=" + this.enabled + ")";
    }

    public /* synthetic */ EGDSTeamTabWithIconAndTextItem(String str, int i14, Modifier modifier, boolean z14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i14, (i15 & 4) != 0 ? Modifier.INSTANCE : modifier, (i15 & 8) != 0 ? true : z14);
    }
}

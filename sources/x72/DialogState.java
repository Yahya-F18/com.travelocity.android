package x72;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DialogState.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, m122960d2 = {"Lx72/d;", "", "", "visibility", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isAccept", "<init>", "(ZLjava/lang/String;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/lang/String;Z)Lx72/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x72.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DialogState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean visibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String identifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isAccept;

    public DialogState() {
        this(false, null, false, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DialogState m258886b(DialogState dialogState, boolean z14, String str, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = dialogState.visibility;
        }
        if ((i14 & 2) != 0) {
            str = dialogState.identifier;
        }
        if ((i14 & 4) != 0) {
            z15 = dialogState.isAccept;
        }
        return dialogState.m258887a(z14, str, z15);
    }

    @NotNull
    /* renamed from: a */
    public final DialogState m258887a(boolean visibility, @NotNull String identifier, boolean isAccept) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new DialogState(visibility, identifier, isAccept);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getVisibility() {
        return this.visibility;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsAccept() {
        return this.isAccept;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialogState)) {
            return false;
        }
        DialogState dialogState = (DialogState) other;
        return this.visibility == dialogState.visibility && Intrinsics.m123810e(this.identifier, dialogState.identifier) && this.isAccept == dialogState.isAccept;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.visibility) * 31) + this.identifier.hashCode()) * 31) + Boolean.hashCode(this.isAccept);
    }

    @NotNull
    public String toString() {
        return "DialogState(visibility=" + this.visibility + ", identifier=" + this.identifier + ", isAccept=" + this.isAccept + ")";
    }

    public DialogState(boolean z14, @NotNull String identifier, boolean z15) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.visibility = z14;
        this.identifier = identifier;
        this.isAccept = z15;
    }

    public /* synthetic */ DialogState(boolean z14, String str, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? "" : str, (i14 & 4) != 0 ? false : z15);
    }
}

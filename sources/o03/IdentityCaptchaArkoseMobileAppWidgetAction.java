package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81345q0;

/* compiled from: IdentityCaptchaArkoseMobileAppWidgetAction.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lo03/s1;", "Lma/m0;", "", "__typename", "Lx03/q0;", "type", "publicKey", "", "inputKeys", "<init>", "(Ljava/lang/String;Lx03/q0;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lx03/q0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lx03/q0;", PhoneLaunchActivity.TAG, "b", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.s1, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class IdentityCaptchaArkoseMobileAppWidgetAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81345q0 type;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String publicKey;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputKeys;

    public IdentityCaptchaArkoseMobileAppWidgetAction(@NotNull String __typename, @NotNull EnumC81345q0 type, @NotNull String publicKey, @NotNull List<String> inputKeys) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(inputKeys, "inputKeys");
        this.__typename = __typename;
        this.type = type;
        this.publicKey = publicKey;
        this.inputKeys = inputKeys;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m176853a() {
        return this.inputKeys;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC81345q0 getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityCaptchaArkoseMobileAppWidgetAction)) {
            return false;
        }
        IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction = (IdentityCaptchaArkoseMobileAppWidgetAction) other;
        return Intrinsics.m123810e(this.__typename, identityCaptchaArkoseMobileAppWidgetAction.__typename) && this.type == identityCaptchaArkoseMobileAppWidgetAction.type && Intrinsics.m123810e(this.publicKey, identityCaptchaArkoseMobileAppWidgetAction.publicKey) && Intrinsics.m123810e(this.inputKeys, identityCaptchaArkoseMobileAppWidgetAction.inputKeys);
    }

    public int hashCode() {
        return (((((this.__typename.hashCode() * 31) + this.type.hashCode()) * 31) + this.publicKey.hashCode()) * 31) + this.inputKeys.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityCaptchaArkoseMobileAppWidgetAction(__typename=" + this.__typename + ", type=" + this.type + ", publicKey=" + this.publicKey + ", inputKeys=" + this.inputKeys + ")";
    }
}

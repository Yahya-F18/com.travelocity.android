package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.um0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatEGDSHeadingFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, m122960d2 = {"Lte/j;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/um0;", "headingType", "__typename", "<init>", "(Ljava/lang/String;Lmd0/um0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", "Lmd0/um0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/um0;", "getHeadingType$annotations", "()V", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.j, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ChatEGDSHeadingFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final um0 headingType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public ChatEGDSHeadingFragment(@NotNull String text, um0 um0Var, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.text = text;
        this.headingType = um0Var;
        this.__typename = __typename;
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

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatEGDSHeadingFragment)) {
            return false;
        }
        ChatEGDSHeadingFragment chatEGDSHeadingFragment = (ChatEGDSHeadingFragment) other;
        return Intrinsics.m123810e(this.text, chatEGDSHeadingFragment.text) && this.headingType == chatEGDSHeadingFragment.headingType && Intrinsics.m123810e(this.__typename, chatEGDSHeadingFragment.__typename);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        um0 um0Var = this.headingType;
        return ((iHashCode + (um0Var == null ? 0 : um0Var.hashCode())) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChatEGDSHeadingFragment(text=" + this.text + ", headingType=" + this.headingType + ", __typename=" + this.__typename + ")";
    }
}

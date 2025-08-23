package p618te;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatEGDSStylizedTextFragment.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u0015\u0010\f¨\u0006!"}, m122960d2 = {"Lte/d0;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "__typename", "<init>", "(Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/sn3;", "b", "()Lmd0/sn3;", PhoneLaunchActivity.TAG, "Lmd0/tn3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/tn3;", "g", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: te.d0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ChatEGDSStylizedTextFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public ChatEGDSStylizedTextFragment(@NotNull String text, sn3 sn3Var, tn3 tn3Var, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.text = text;
        this.theme = sn3Var;
        this.weight = tn3Var;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: b, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    /* renamed from: c, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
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
        if (!(other instanceof ChatEGDSStylizedTextFragment)) {
            return false;
        }
        ChatEGDSStylizedTextFragment chatEGDSStylizedTextFragment = (ChatEGDSStylizedTextFragment) other;
        return Intrinsics.m123810e(this.text, chatEGDSStylizedTextFragment.text) && this.theme == chatEGDSStylizedTextFragment.theme && this.weight == chatEGDSStylizedTextFragment.weight && Intrinsics.m123810e(this.__typename, chatEGDSStylizedTextFragment.__typename);
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        sn3 sn3Var = this.theme;
        int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        return ((iHashCode2 + (tn3Var != null ? tn3Var.hashCode() : 0)) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChatEGDSStylizedTextFragment(text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", __typename=" + this.__typename + ")";
    }
}

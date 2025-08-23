package ge;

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

/* compiled from: EgdsStylizedText.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e¨\u0006!"}, m122960d2 = {"Lge/c9;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "size", "<init>", "(Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;Ljava/lang/String;)Lge/c9;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lmd0/sn3;", "()Lmd0/sn3;", PhoneLaunchActivity.TAG, "Lmd0/tn3;", "()Lmd0/tn3;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.c9, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsStylizedText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final sn3 theme;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final tn3 weight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String size;

    public EgdsStylizedText(@NotNull String text, sn3 sn3Var, tn3 tn3Var, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.theme = sn3Var;
        this.weight = tn3Var;
        this.size = str;
    }

    /* renamed from: b */
    public static /* synthetic */ EgdsStylizedText m87431b(EgdsStylizedText egdsStylizedText, String str, sn3 sn3Var, tn3 tn3Var, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = egdsStylizedText.text;
        }
        if ((i14 & 2) != 0) {
            sn3Var = egdsStylizedText.theme;
        }
        if ((i14 & 4) != 0) {
            tn3Var = egdsStylizedText.weight;
        }
        if ((i14 & 8) != 0) {
            str2 = egdsStylizedText.size;
        }
        return egdsStylizedText.m87432a(str, sn3Var, tn3Var, str2);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsStylizedText m87432a(@NotNull String text, sn3 theme, tn3 weight, String size) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new EgdsStylizedText(text, theme, weight, size);
    }

    /* renamed from: c, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: e, reason: from getter */
    public final sn3 getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsStylizedText)) {
            return false;
        }
        EgdsStylizedText egdsStylizedText = (EgdsStylizedText) other;
        return Intrinsics.m123810e(this.text, egdsStylizedText.text) && this.theme == egdsStylizedText.theme && this.weight == egdsStylizedText.weight && Intrinsics.m123810e(this.size, egdsStylizedText.size);
    }

    /* renamed from: f, reason: from getter */
    public final tn3 getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        sn3 sn3Var = this.theme;
        int iHashCode2 = (iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode())) * 31;
        tn3 tn3Var = this.weight;
        int iHashCode3 = (iHashCode2 + (tn3Var == null ? 0 : tn3Var.hashCode())) * 31;
        String str = this.size;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsStylizedText(text=" + this.text + ", theme=" + this.theme + ", weight=" + this.weight + ", size=" + this.size + ")";
    }
}

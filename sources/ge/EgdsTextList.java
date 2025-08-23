package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTextList.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ>\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0018\u0010#¨\u0006$"}, m122960d2 = {"Lge/ha;", "Lma/m0;", "", "__typename", "Lge/vb;", "egdsUnorderedList", "Lge/j1;", "egdsBulletedList", "Lge/y9;", "egdsTextIconsList", "<init>", "(Ljava/lang/String;Lge/vb;Lge/j1;Lge/y9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lge/vb;Lge/j1;Lge/y9;)Lge/ha;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Lge/vb;", "()Lge/vb;", "Lge/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/j1;", "g", "Lge/y9;", "()Lge/y9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.ha, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsTextList implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsUnorderedList egdsUnorderedList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsBulletedList egdsBulletedList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsTextIconsList egdsTextIconsList;

    public EgdsTextList(@NotNull String __typename, EgdsUnorderedList c29657vb, EgdsBulletedList c29489j1, EgdsTextIconsList c29694y9) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsUnorderedList = c29657vb;
        this.egdsBulletedList = c29489j1;
        this.egdsTextIconsList = c29694y9;
    }

    /* renamed from: b */
    public static /* synthetic */ EgdsTextList m87679b(EgdsTextList egdsTextList, String str, EgdsUnorderedList c29657vb, EgdsBulletedList c29489j1, EgdsTextIconsList c29694y9, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = egdsTextList.__typename;
        }
        if ((i14 & 2) != 0) {
            c29657vb = egdsTextList.egdsUnorderedList;
        }
        if ((i14 & 4) != 0) {
            c29489j1 = egdsTextList.egdsBulletedList;
        }
        if ((i14 & 8) != 0) {
            c29694y9 = egdsTextList.egdsTextIconsList;
        }
        return egdsTextList.m87680a(str, c29657vb, c29489j1, c29694y9);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsTextList m87680a(@NotNull String __typename, EgdsUnorderedList egdsUnorderedList, EgdsBulletedList egdsBulletedList, EgdsTextIconsList egdsTextIconsList) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new EgdsTextList(__typename, egdsUnorderedList, egdsBulletedList, egdsTextIconsList);
    }

    /* renamed from: c, reason: from getter */
    public final EgdsBulletedList getEgdsBulletedList() {
        return this.egdsBulletedList;
    }

    /* renamed from: d, reason: from getter */
    public final EgdsTextIconsList getEgdsTextIconsList() {
        return this.egdsTextIconsList;
    }

    /* renamed from: e, reason: from getter */
    public final EgdsUnorderedList getEgdsUnorderedList() {
        return this.egdsUnorderedList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsTextList)) {
            return false;
        }
        EgdsTextList egdsTextList = (EgdsTextList) other;
        return Intrinsics.m123810e(this.__typename, egdsTextList.__typename) && Intrinsics.m123810e(this.egdsUnorderedList, egdsTextList.egdsUnorderedList) && Intrinsics.m123810e(this.egdsBulletedList, egdsTextList.egdsBulletedList) && Intrinsics.m123810e(this.egdsTextIconsList, egdsTextList.egdsTextIconsList);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsUnorderedList c29657vb = this.egdsUnorderedList;
        int iHashCode2 = (iHashCode + (c29657vb == null ? 0 : c29657vb.hashCode())) * 31;
        EgdsBulletedList c29489j1 = this.egdsBulletedList;
        int iHashCode3 = (iHashCode2 + (c29489j1 == null ? 0 : c29489j1.hashCode())) * 31;
        EgdsTextIconsList c29694y9 = this.egdsTextIconsList;
        return iHashCode3 + (c29694y9 != null ? c29694y9.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsTextList(__typename=" + this.__typename + ", egdsUnorderedList=" + this.egdsUnorderedList + ", egdsBulletedList=" + this.egdsBulletedList + ", egdsTextIconsList=" + this.egdsTextIconsList + ")";
    }
}

package defpackage;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsParagraph;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsPlacardMoreInfo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lb0;", "", "", "title", "", "Lge/i6;", "content", "Lkotlin/Pair;", "dismissEvent", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/Pair;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "Lkotlin/Pair;", "()Lkotlin/Pair;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class MoreInfoSheet {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsParagraph> content;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Pair<String, String> dismissEvent;

    public MoreInfoSheet(String str, List<EgdsParagraph> list, Pair<String, String> pair) {
        this.title = str;
        this.content = list;
        this.dismissEvent = pair;
    }

    /* renamed from: a */
    public final List<EgdsParagraph> m26264a() {
        return this.content;
    }

    /* renamed from: b */
    public final Pair<String, String> m26265b() {
        return this.dismissEvent;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreInfoSheet)) {
            return false;
        }
        MoreInfoSheet moreInfoSheet = (MoreInfoSheet) other;
        return Intrinsics.m123810e(this.title, moreInfoSheet.title) && Intrinsics.m123810e(this.content, moreInfoSheet.content) && Intrinsics.m123810e(this.dismissEvent, moreInfoSheet.dismissEvent);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EgdsParagraph> list = this.content;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Pair<String, String> pair = this.dismissEvent;
        return iHashCode2 + (pair != null ? pair.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MoreInfoSheet(title=" + this.title + ", content=" + this.content + ", dismissEvent=" + this.dismissEvent + ")";
    }
}

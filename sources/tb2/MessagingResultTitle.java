package tb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;
import qr1.C62965j;
import qr1.C62970o;

/* compiled from: LodgingMessagingResultData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0017\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m122960d2 = {"Ltb2/z;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lqr1/o;", "mark", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "Lqr1/j;", "illustration", "<init>", "(Ljava/lang/String;Lqr1/o;Lqr1/d;Lqr1/j;)V", "", "e", "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lqr1/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqr1/o;", "Lqr1/d;", "()Lqr1/d;", "Lqr1/j;", "()Lqr1/j;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.z, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class MessagingResultTitle {

    /* renamed from: e */
    public static final int f288970e = (C62965j.f251167c | C62959d.f251130g) | C62970o.f251191d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C62970o mark;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final C62965j illustration;

    public MessagingResultTitle() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    /* renamed from: b, reason: from getter */
    public final C62965j getIllustration() {
        return this.illustration;
    }

    /* renamed from: c, reason: from getter */
    public final C62970o getMark() {
        return this.mark;
    }

    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: e */
    public final boolean m224940e() {
        return (this.mark == null && this.icon == null && this.illustration == null) ? false : true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessagingResultTitle)) {
            return false;
        }
        MessagingResultTitle messagingResultTitle = (MessagingResultTitle) other;
        return Intrinsics.m123810e(this.text, messagingResultTitle.text) && Intrinsics.m123810e(this.mark, messagingResultTitle.mark) && Intrinsics.m123810e(this.icon, messagingResultTitle.icon) && Intrinsics.m123810e(this.illustration, messagingResultTitle.illustration);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C62970o c62970o = this.mark;
        int iHashCode2 = (iHashCode + (c62970o == null ? 0 : c62970o.hashCode())) * 31;
        C62959d c62959d = this.icon;
        int iHashCode3 = (iHashCode2 + (c62959d == null ? 0 : c62959d.hashCode())) * 31;
        C62965j c62965j = this.illustration;
        return iHashCode3 + (c62965j != null ? c62965j.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessagingResultTitle(text=" + this.text + ", mark=" + this.mark + ", icon=" + this.icon + ", illustration=" + this.illustration + ")";
    }

    public MessagingResultTitle(String str, C62970o c62970o, C62959d c62959d, C62965j c62965j) {
        this.text = str;
        this.mark = c62970o;
        this.icon = c62959d;
        this.illustration = c62965j;
    }

    public /* synthetic */ MessagingResultTitle(String str, C62970o c62970o, C62959d c62959d, C62965j c62965j, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : c62970o, (i14 & 4) != 0 ? null : c62959d, (i14 & 8) != 0 ? null : c62965j);
    }
}

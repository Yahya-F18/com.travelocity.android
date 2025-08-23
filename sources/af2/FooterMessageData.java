package af2;

import cd2.AbstractC7926l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62970o;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Laf2/f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcd2/l;", "style", "Lqr1/o;", "mark", "<init>", "(Ljava/lang/String;Lcd2/l;Lqr1/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcd2/l;", "()Lcd2/l;", "Lqr1/o;", "()Lqr1/o;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: af2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FooterMessageData {

    /* renamed from: d */
    public static final int f3904d = C62970o.f251191d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC7926l style;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final C62970o mark;

    public FooterMessageData(@NotNull String text, @NotNull AbstractC7926l style, C62970o c62970o) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        this.text = text;
        this.style = style;
        this.mark = c62970o;
    }

    /* renamed from: a, reason: from getter */
    public final C62970o getMark() {
        return this.mark;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC7926l getStyle() {
        return this.style;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FooterMessageData)) {
            return false;
        }
        FooterMessageData footerMessageData = (FooterMessageData) other;
        return Intrinsics.m123810e(this.text, footerMessageData.text) && Intrinsics.m123810e(this.style, footerMessageData.style) && Intrinsics.m123810e(this.mark, footerMessageData.mark);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.style.hashCode()) * 31;
        C62970o c62970o = this.mark;
        return iHashCode + (c62970o == null ? 0 : c62970o.hashCode());
    }

    @NotNull
    public String toString() {
        return "FooterMessageData(text=" + this.text + ", style=" + this.style + ", mark=" + this.mark + ")";
    }
}
